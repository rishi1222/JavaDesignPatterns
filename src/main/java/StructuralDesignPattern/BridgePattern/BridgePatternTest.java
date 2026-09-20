package StructuralDesignPattern.BridgePattern;

/**
 * Created by rishikapoor on 07/11/2017.
 */
public class BridgePatternTest {

    public static void main(String[] args) {
        Shape tri = new Triangle(new RedColor());
        tri.applyColor();

        Shape pent = new Pentagon(new GreenColor());
        pent.applyColor();
    }
}
