class ForwardThread extends Thread {

    public void run() {

        for (char ch = 'A'; ch <= 'Z'; ch++) {

            System.out.println("Forward Thread: " + ch);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class ReverseThread extends Thread {

    public void run() {

        for (char ch = 'Z'; ch >= 'A'; ch--) {

            System.out.println("Reverse Thread: " + ch);

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

public class Prog4 {

    public static void main(String[] args) throws InterruptedException {

        ForwardThread t1 = new ForwardThread();
        ReverseThread t2 = new ReverseThread();

        // Start first thread
        t1.start();

        // Main thread waits until t1 finishes
        t1.join();

        // Start second thread only after t1 finishes
        t2.start();

        // Main thread waits until t2 finishes
        t2.join();

        System.out.println("\nBoth threads have finished.");
    }
}