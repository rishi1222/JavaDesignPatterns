package CreationalDesignPattern.singleton;

import java.io.IOException;

/**
 * Created by rishikapoor on 05/12/2016.
 */
public class EagerInitializedSingleton {

    private static final EagerInitializedSingleton instance = new EagerInitializedSingleton();

    //private constructor to avoid client applications to use constructor
    private EagerInitializedSingleton() {
    }

    public static EagerInitializedSingleton getInstance() {
        return instance;
    }


    public static void main(String args[]) throws IOException {

        //EagerInitializedSingleton singleInstance =  EagerInitializedSingleton.getInstance();
        //singleInstance.demoMethod();
    }
}
