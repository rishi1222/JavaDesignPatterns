package StructuralDesignPattern.Decorator;

/**
 * Created by rishikapoor on 08/11/2017.
 */
public class BasicCar implements Car {

    @Override
    public void assemble() {
        System.out.print("Basic Car.");
    }
}
