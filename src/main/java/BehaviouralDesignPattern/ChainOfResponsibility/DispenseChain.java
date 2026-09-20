package BehaviouralDesignPattern.ChainOfResponsibility;

/**
 * Created by rishikapoor on 06/12/2017.
 */
public interface DispenseChain {

    void setNextChain(DispenseChain nextChain);

    void dispense(Currency cur);
}
