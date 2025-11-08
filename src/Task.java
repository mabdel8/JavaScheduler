import java.sql.Timestamp;

public class Task implements Comparable<Task>{
    private int id;
    private String name;
    private State state;
    private int priority;
    private Timestamp timeCreated;
    private Runnable action;

    enum State {
        NEW,
        QUEUED,
        RUNNING,
        COMPLETED,
        FAILED
    }

    public Task(int id, String name, int priority, Runnable action){
        this.id = id;
        this.name = name;
        this.state = State.NEW;
        this.priority = priority;
        this.action = action;
        this.timeCreated = new Timestamp(System.currentTimeMillis());
    }

    public int getPriority() {
        return priority;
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

    public Timestamp getTimeCreated() {
        return timeCreated;
    }

    public void setTimeCreated(Timestamp timeCreated) {
        this.timeCreated = timeCreated;
    }

    public Runnable getAction() {
        return action;
    }

    public void setAction(Runnable action) {
        this.action = action;
    }

    public void run() {
        this.state = State.RUNNING;
        try {
            action.run();
            this.state = State.COMPLETED;
        } catch(Exception e) {
            this.state = State.FAILED;
        }
    }

    @Override
    public int compareTo(Task other){
        int cmp = Integer.compare(other.priority, this.priority);
        if (cmp == 0){
            return this.timeCreated.compareTo(other.timeCreated);
        }
        return cmp;
    }

}
