package CreationalDesignPattern.singleton;

/**
 * Created by rishikapoor on 06/12/2016.
 */
public class ThreadStatesConstant {

    public enum ThreadStates {
        START,
        RUNNING,
        WAITING,
        DEAD;
    }

    public static final int START = 1;
    public static final int WAITING = 2;
    public static final int RUNNING = 3;
    public static final int DEAD = 4;



    private static void benefitsOfEnumOverConstants() {

        ThreadStates value;
        value = ThreadStates.valueOf(ThreadStates.class,"DEAD");
        //Enum values are fixed
        simpleEnumExample(ThreadStates.START);
        simpleEnumExample(ThreadStates.WAITING);
        simpleEnumExample(ThreadStates.RUNNING);
        simpleEnumExample(ThreadStates.DEAD);
        simpleEnumExample(value);

        simpleConstantsExample(1);
        simpleConstantsExample(2);
        simpleConstantsExample(3);
        simpleConstantsExample(4);
        //we can pass any int constant
        simpleConstantsExample(5);
    }

    private static void simpleEnumExample(ThreadStates th) {
        if(th == ThreadStates.START) System.out.println("Thread started");
        else if (th == ThreadStates.WAITING) System.out.println("Thread is waiting");
        else if (th == ThreadStates.RUNNING) System.out.println("Thread is running");
        else System.out.println("Thread is dead");
    }

    private static void simpleConstantsExample(int i) {
        if(i == ThreadStatesConstant.START) System.out.println("Thread started");
        else if (i == ThreadStatesConstant.WAITING) System.out.println("Thread is waiting");
        else if (i == ThreadStatesConstant.RUNNING) System.out.println("Thread is running");
        else System.out.println("Thread is dead");
    }

    public static  void main(String args[])
    {
        ThreadStatesConstant.benefitsOfEnumOverConstants();

    }
}
