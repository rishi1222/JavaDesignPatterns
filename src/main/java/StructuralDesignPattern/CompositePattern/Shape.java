package StructuralDesignPattern.CompositePattern;

/**
 * Created by rishi kapoor on 04/01/2017.
 */
//Composite pattern base component defines the common methods for leaf and composites. We can create a
//class shape with the method draw(String fillColour) to draw the shape with given colour
public interface Shape {
    public void draw(String fillColor);
}
