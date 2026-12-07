package CreationalDesignPattern.singleton;

/**
 * Created by rishikapoor on 06/12/2016.
 */

//By making the initialization method as synchronized we can make this thread safe however there
//there is a decrease in performance associated with the synchronized method, we can avoid this by adding
// double check locking method is used. In this approach , the synchronized block is used inside the
// if condition with an additional check to ensure that only one instance of singleton class is created
public class ThreadSafeSingleton {

    private static ThreadSafeSingleton instance;

    private ThreadSafeSingleton(){}

    public static synchronized ThreadSafeSingleton getInstance(){
        if(instance == null){
            instance = new ThreadSafeSingleton();
        }
        return instance;
    }

    public static ThreadSafeSingleton   getInstanceUsingDoubleLocking(){
        if(instance == null){
            synchronized (ThreadSafeSingleton.class) {
                if(instance == null){
                    instance = new ThreadSafeSingleton();
                }
            }
        }
        return instance;
    }

}
