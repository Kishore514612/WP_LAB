class PriorityThread extends Thread {

    PriorityThread(String name) {
        super(name);
    }

    public void run() {
        try {
            if (getPriority() >= 9) {
                System.out.println(getName() + " is going to sleep...");
                Thread.sleep(5000);
            }

            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + " running - " + i);
                Thread.sleep(500);
            }

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Prog2 {

    public static void main(String[] args) throws Exception {

        PriorityThread t1 = new PriorityThread("Thread 1");
        PriorityThread t2 = new PriorityThread("Thread 2");
        PriorityThread t3 = new PriorityThread("Thread 3");
        PriorityThread t4 = new PriorityThread("Thread 4");
        PriorityThread t5 = new PriorityThread("Thread 5");

        // Assign different priorities
        t1.setPriority(5);
        t2.setPriority(6);
        t3.setPriority(7);
        t4.setPriority(9);
        t5.setPriority(10);

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        // Check whether threads are alive
        System.out.println("\nChecking thread status...");

        System.out.println("Thread 1 alive: " + t1.isAlive());
        System.out.println("Thread 2 alive: " + t2.isAlive());
        System.out.println("Thread 3 alive: " + t3.isAlive());
        System.out.println("Thread 4 alive: " + t4.isAlive());
        System.out.println("Thread 5 alive: " + t5.isAlive());

        // Wait for all threads
        t1.join();
        t2.join();
        t3.join();
        t4.join();
        t5.join();

        System.out.println("\nAll threads completed.");
        System.out.println("Thread 4 and Thread 5 were the highest-priority threads.");
        System.out.println("Thread 5 is considered the long-lasting thread because it has priority 10 and slept for 5 seconds.");
    }
}