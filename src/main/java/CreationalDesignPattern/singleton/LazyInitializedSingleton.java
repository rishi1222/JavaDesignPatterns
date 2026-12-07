package CreationalDesignPattern.singleton;

/**
 * Created by rishikapoor on 06/12/2016.
 */

//Lazy initialization method to implement Singleton pattern creates the instance in the global
//access method. Here is the sample code for creating Singleton class with this approach

public class LazyInitializedSingleton {

    private static LazyInitializedSingleton instance;

    private LazyInitializedSingleton() {
    }

    public static LazyInitializedSingleton getInstance() {
        if (instance == null) {
            instance = new LazyInitializedSingleton();
            System.out.print("No initialization takes place here unless called");
        }
        return instance;
    }

    public static void main(String args[]) {

    }
}
