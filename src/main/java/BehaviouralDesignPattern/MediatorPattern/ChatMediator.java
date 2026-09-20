package BehaviouralDesignPattern.MediatorPattern;

/**
 * Created by rishikapoor on 06/12/2017.
 */
public interface ChatMediator {

    public void sendMessage(String msg, User user);

    void addUser(User user);
}
