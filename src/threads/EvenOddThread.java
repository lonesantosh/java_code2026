package threads;
class EvenOddNumber{
    int number = 1;
    int max = 10;

    synchronized void printOdd() throws InterruptedException {
        while (number <= max) {
            while (number % 2 == 0) {
                wait();
            }
            if (number <= max) {
                System.out.println("Odd: " + number);
                number++;
                notify();
            }
        }
    }
    synchronized void printEven() throws InterruptedException {
        while (number <= max) {
            while (number % 2 != 0) {
                wait();
            }

            if (number <= max) {
                System.out.println("Even: " + number);
                number++;
                notify();
            }
        }
    }
}
public class EvenOddThread {
    static void main(String[] args) {
        EvenOddNumber obj = new EvenOddNumber();

        Thread oddThread = new Thread(() -> {
            try {
                obj.printOdd();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread evenThread = new Thread(() -> {
            try {
                obj.printEven();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        oddThread.start();
        evenThread.start();
    }
}
