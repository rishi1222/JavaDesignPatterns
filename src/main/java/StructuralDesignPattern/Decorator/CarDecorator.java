package StructuralDesignPattern.Decorator;

/**
 * Created by rishikapoor on 08/11/2017.
 */
public class CarDecorator implements Car {

    protected Car car;

    public CarDecorator(Car c){
        this.car=c;
    }

    @Override
    public void assemble() {
        this.car.assemble();
    }
}
