package interview;

public class SingleTonDemo {
    private static SingleTonDemo instance;

    // Prevent object creation from outside
    private SingleTonDemo() {
    }

    public static SingleTonDemo getInstance() {
        if (instance == null) {
            instance = new SingleTonDemo();
        }
        return instance;
    }

    void show() {
        System.out.println("SingleTonDemo object");
    }
}
