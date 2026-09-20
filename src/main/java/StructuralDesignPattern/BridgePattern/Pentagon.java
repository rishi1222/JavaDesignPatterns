package StructuralDesignPattern.BridgePattern;

/**
 * Created by rishikapoor on 16/01/2017.
 */
public class Pentagon extends Shape{

    public Pentagon(Color c) {
        super(c);
    }

    @Override
    public void applyColor() {
        System.out.print("Pentagon filled with color ");
        color.applyColor();
    }

}
