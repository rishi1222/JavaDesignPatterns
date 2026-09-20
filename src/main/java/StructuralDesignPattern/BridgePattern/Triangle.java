package StructuralDesignPattern.BridgePattern;

/**
 * Created by rishikapoor on 16/01/2017.
 */
public class Triangle extends Shape{

    public Triangle(Color c) {
        super(c);
    }

    @Override
    public void applyColor() {
        System.out.print("Triangle filled with color ");
        color.applyColor();
    }

}
