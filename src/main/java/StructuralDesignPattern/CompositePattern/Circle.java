package StructuralDesignPattern.CompositePattern;

/**
 * Created by rishikapoor on 04/01/2017.
 */
public class Circle implements Shape {

    @Override
    public void draw(String fillColor) {
        System.out.println("Drawing Circle with color "+fillColor);
    }

}
