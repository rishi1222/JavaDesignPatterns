package CreationalDesign.singleton;

/**
 * Created by rishikapoor on 06/12/2016.
 */
// The private inner class contains the instance of the singleton class. When the singleton class is loaded
// SingletonHelper class is not loaded is not loaded into memory and only when someone calls getInstance method
// this class gets loaded and creats the singleton class instance


public class BillPughSingleton {

    private BillPughSingleton(){}

    private static class SingletonHelper{
        private static final BillPughSingleton INSTANCE = new BillPughSingleton();
    }

    public static BillPughSingleton getInstance(){
        return SingletonHelper.INSTANCE;
    }
}