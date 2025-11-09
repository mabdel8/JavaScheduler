import java.util.PriorityQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

public class Scheduler {
    private final PriorityBlockingQueue<Task> tasks;
    private volatile boolean running = false;
    private Thread workerThread;

    public Scheduler(){
        this.tasks = new PriorityBlockingQueue<>();
    }

    public void addTask(Task task){
        task.setState(Task.State.QUEUED);
        tasks.add(task);
    }

    public Task getNextTask(){
        return tasks.peek();
    }

    public void start(){
        running = true;
        workerThread = new Thread(() -> {
            while(running){
                try {
                    Task newTask = tasks.peek();

                    if (newTask == null){
                        newTask = tasks.take();

                        if (newTask != null){
                            tasks.offer(newTask);
                        }

                        continue;
                    }

                    long now = System.currentTimeMillis();
                    long delay = newTask.getScheduledExecutionTime() - now;

                    if (delay <= 0){
                        Task taskToExecute = tasks.poll();

                        if(taskToExecute != null){
                            executeTask(taskToExecute);

                            if (taskToExecute.getTaskType() == Task.TaskType.RECURRING){
                                long nextExecutionTime = taskToExecute.getScheduledExecutionTime() + taskToExecute.getIntervalMillis();

                                taskToExecute.setScheduledExecutionTime(nextExecutionTime);

                                taskToExecute.setState(Task.State.QUEUED);

                                tasks.offer(taskToExecute);
                            }
                        }
                    } else {
                        Task interruptingTask = tasks.poll(delay, TimeUnit.MILLISECONDS);

                        if (interruptingTask != null) {
                            tasks.offer(interruptingTask);
                        }
                    }
                }catch (InterruptedException e){
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception e) {
                    System.err.println("Error in scheduler: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
        workerThread.start();
    }

    public void executeTask(Task task){
        task.setState(Task.State.RUNNING);
        try{
            task.getAction().run();
            task.setState(Task.State.COMPLETED);
        } catch (Exception e) {
            task.setState(Task.State.FAILED);
            // In production, log the failure
            System.err.println("Task " + task.getName() + " failed: " + e.getMessage());
        }
    }

    public void stop(){
        running = false;
        workerThread.interrupt();
    }
}
