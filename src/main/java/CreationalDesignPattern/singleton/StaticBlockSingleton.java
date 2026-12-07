package CreationalDesignPattern.singleton;

/**
 * Created by rishikapoor on 06/12/2016.
 */

//Static block singleton class is just like Eager Singleton except it allows exception handling
//since the instance of the class is created in a static block; the other feature is you dont have to
// instantiate the class as the static block gets executed while loading the class;


public class StaticBlockSingleton {

    private static StaticBlockSingleton instance;

    private StaticBlockSingleton() {
    }

    //static block initialization for exception handling
    static {
        try {
            instance = new StaticBlockSingleton();
            System.out.println("The instance has been created");
        } catch (Exception e) {
            throw new RuntimeException("Exception occured in creating singleton instance");
        }
    }

    public static StaticBlockSingleton getInstance() {
        return instance;
    }

    public static void main(String args[]) {

    }
}
