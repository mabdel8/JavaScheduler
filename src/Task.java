import java.sql.Timestamp;

public class Task implements Comparable<Task>{
    private int id;
    private String name;
    private volatile State state;
    private int priority;
    private long timeCreated;
    private Runnable action;
    private TaskType taskType;
    private long scheduledExecutionTime;
    private long intervalMillis;

    enum TaskType {
        ONE_TIME,
        RECURRING,
        CRON
    }

    enum State {
        NEW,
        QUEUED,
        RUNNING,
        COMPLETED,
        FAILED
    }

    // For one-time tasks
    public Task(int id, String name, int priority, Runnable action,
                long scheduledExecutionTime) {
        this(id, name, priority, action, TaskType.ONE_TIME, scheduledExecutionTime);
    }

    // For recurring tasks
    public Task(int id, String name, int priority, Runnable action,
                long scheduledExecutionTime, long intervalMillis) {
        this(id, name, priority, action, TaskType.RECURRING, scheduledExecutionTime);
        this.intervalMillis = intervalMillis;
    }

    private Task(int id, String name, int priority, Runnable action, TaskType taskType, long scheduledExecutionTime){
        this.id = id;
        this.name = name;
        this.state = State.NEW;
        this.priority = priority;
        this.action = action;
        this.timeCreated = System.currentTimeMillis();
        this.taskType = taskType;
        this.scheduledExecutionTime = scheduledExecutionTime;
    }

    public int getPriority() {
        return priority;
    }

    public long getScheduledExecutionTime() {
        return scheduledExecutionTime;
    }

    public TaskType getTaskType() {
        return taskType;
    }

    public void setTaskType(TaskType taskType) {
        this.taskType = taskType;
    }

    public void setScheduledExecutionTime(long scheduledExecutionTime) {
        this.scheduledExecutionTime = scheduledExecutionTime;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getTimeCreated() {
        return timeCreated;
    }

    public void setTimeCreated(long timeCreated) {
        this.timeCreated = timeCreated;
    }

    public Runnable getAction() {
        return action;
    }

    public void setAction(Runnable action) {
        this.action = action;
    }

    public long getIntervalMillis() {
        return intervalMillis;
    }

    public void setIntervalMillis(long intervalMillis) {
        this.intervalMillis = intervalMillis;
    }


    @Override
    public int compareTo(Task other){
        int timeComparison = Long.compare(this.scheduledExecutionTime, other.scheduledExecutionTime);
        if (timeComparison != 0){
            return timeComparison;
        }

        int priorityComparison = Integer.compare(other.priority,this.priority);
        if (priorityComparison != 0){
            return priorityComparison;
        }

        return Long.compare(this.timeCreated, other.timeCreated);
    }

}
