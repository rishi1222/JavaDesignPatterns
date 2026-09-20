package StructuralDesignPattern.Adaptor.SocketExample;

/**
 * Created by rishikapoor on 04/01/2017.
 */
public interface SocketAdapter {

    public Volt get120Volt();

    public Volt get12Volt();

    public Volt get3Volt();
}
