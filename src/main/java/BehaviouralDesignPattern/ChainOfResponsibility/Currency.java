package BehaviouralDesignPattern.ChainOfResponsibility;

/**
 * Created by rishikapoor on 06/12/2017.
 */
public class Currency {

    private int amount;

    public Currency(int amt){
        this.amount=amt;
    }

    public int getAmount(){
        return this.amount;
    }
}