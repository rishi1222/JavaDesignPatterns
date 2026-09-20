package StructuralDesignPattern.CompositePattern;

/**
 * Created by rishikapoor on 04/01/2017.
 */
//Leaf component Triangle
public class Triangle implements Shape {

    @Override
    public void draw(String fillColor) {
        System.out.println("Drawing Triangle with color "+fillColor);
    }

}
