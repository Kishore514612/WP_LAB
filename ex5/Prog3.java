import java.util.Random;

class NumberGenerator extends Thread {

    public void run() {

        Random random = new Random();

        for (int i = 1; i <= 5; i++) {

            int number = random.nextInt(100);

            System.out.println("\nGenerated number: " + number);

            if (number % 2 == 0) {
                EvenThread even = new EvenThread(number);
                even.start();
            } else {
                OddThread odd = new OddThread(number);
                odd.start();
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class EvenThread extends Thread {

    int number;

    EvenThread(int number) {
        this.number = number;
    }

    public void run() {
        System.out.println(
            "Even number: " + number +
            " | Square: " + (number * number)
        );
    }
}

class OddThread extends Thread {

    int number;

    OddThread(int number) {
        this.number = number;
    }

    public void run() {
        System.out.println(
            "Odd number: " + number +
            " | Cube: " + (number * number * number)
        );
    }
}

public class Prog3 {

    public static void main(String[] args) {

        NumberGenerator generator = new NumberGenerator();

        generator.start();
    }
}