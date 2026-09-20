package StructuralDesignPattern.CompositePattern;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by rishikapoor on 04/01/2017.
 */

//Notice that composites also implements component and behaves similar to leaf except that it can
//contain group of leaf elements.

public class Drawing implements Shape{

    //collection of Shapes
    private List<Shape> shapes = new ArrayList<Shape>();

    @Override
    public void draw(String fillColor) {
        for(Shape sh : shapes)
        {
            sh.draw(fillColor);
        }
    }

    //adding shape to drawing
    public void add(Shape s){
        this.shapes.add(s);
    }

    //removing shape from drawing
    public void remove(Shape s){
        shapes.remove(s);
    }

    //removing all the shapes
    public void clear(){
        System.out.println("Clearing all the shapes from drawing");
        this.shapes.clear();
    }
}
