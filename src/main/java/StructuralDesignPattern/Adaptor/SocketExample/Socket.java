package StructuralDesignPattern.Adaptor.SocketExample;

/**
 * Created by rishikapoor on 04/01/2017.
 */
public class Socket {

    public Volt getVolt(){
        return new Volt(120);
    }
}
