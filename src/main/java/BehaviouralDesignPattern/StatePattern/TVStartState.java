package BehaviouralDesignPattern.StatePattern;

/**
 * Created by rishikapoor on 21/12/2017.
 */
public class TVStartState implements State {

    @Override
    public void doAction() {
        System.out.println("TV is turned ON");
    }

}
