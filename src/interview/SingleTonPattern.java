package interview;

import java.io.Serializable;

class SingleTonPattern implements Serializable, Cloneable{

    private static final SingleTonPattern INSTANCE = new SingleTonPattern();

    private SingleTonPattern() {
        if (INSTANCE != null) {
            throw new RuntimeException("Singleton object already created");
        }
    }
    public static SingleTonPattern getInstance() {
        return INSTANCE;
    }
    // Prevent Reflection
    private static boolean initialized = false;

    // Prevent Serialization and Deserialization
    protected Object readResolve() {
        return INSTANCE;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return INSTANCE;
    }
    
}