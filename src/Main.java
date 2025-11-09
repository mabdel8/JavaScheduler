//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws InterruptedException {
    Scheduler scheduler = new Scheduler();
    scheduler.start();

    long now = System.currentTimeMillis();

    // One-time task in 2 seconds
    Task task1 = new Task(1, "One-time", 5,
            () -> System.out.println("One-time executed at " + (System.currentTimeMillis() - now) + "ms"),
            now + 2000);

    // Recurring task starting in 1 second, every 2 seconds
    Task task2 = new Task(2, "Recurring", 5,
            () -> System.out.println("Recurring executed at " + (System.currentTimeMillis() - now) + "ms"),
            now + 1000, 2000);

    scheduler.addTask(task1);
    scheduler.addTask(task2);

    Thread.sleep(10000);
    scheduler.stop();
}
