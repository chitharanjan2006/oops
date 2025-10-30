// BackgroundTask.java
public class backgroundtask implements Runnable {
    private final String message;

    public backgroundtask(String message) { this.message = message; }

    @Override
    public void run() {
        try {
            System.out.println("[BackgroundTask] " + message);
            Thread.sleep(500); // simulate short init
            System.out.println("[BackgroundTask] Initialization complete.");
        } catch (InterruptedException e) {
            System.out.println("[BackgroundTask] Interrupted.");
        }
    }
}