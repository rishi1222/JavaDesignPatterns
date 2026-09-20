package StructuralDesignPattern.ProxyPattern.SocketExample;

/**
 * Created by rishikapoor on 06/01/2017.
 */
interface SocketInterface {
    String readLine();
    void  writeLine( String str );
    void  dispose();
}
