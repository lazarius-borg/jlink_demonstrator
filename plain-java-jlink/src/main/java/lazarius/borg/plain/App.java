package lazarius.borg.plain;

public class App {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello World! (Plain Java Jlink)");
        // Keep alive to allow metric inspection (memory, etc.)
        // Sleeping for 5 minutes
        Thread.sleep(300000);
    }
}
