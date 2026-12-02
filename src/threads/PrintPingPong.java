package threads;

class PingPong {
    private boolean pingTurn = true;
    // true = ping's turn, false = pong's turn

    public synchronized void printPing() {
        for (int i = 0; i < 5; i++) {
            while (!pingTurn) { // if it's not ping's turn, wait
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Ping");
            pingTurn = false; // next turn = pong
            notify(); // wake up pong thread
        }
    }

    public synchronized void printPong() {
        for (int i = 0; i < 5; i++) {
            while (pingTurn) { // if it's not pong's turn, wait
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            System.out.println("Pong");
            pingTurn = true; // next turn = ping
            notify(); // wake up ping thread
        }
    }
}
public class PrintPingPong {
    static void main(String[] args) {
        PingPong obj = new PingPong();

        Thread t1 = new Thread(() -> obj.printPing());
        Thread t2 = new Thread(() -> obj.printPong());

        t1.start();
        t2.start();
    }

}
