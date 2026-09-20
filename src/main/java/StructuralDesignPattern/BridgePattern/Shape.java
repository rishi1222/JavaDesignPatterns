package StructuralDesignPattern.BridgePattern;

/**
 * Created by rishikapoor on 16/01/2017.
 */
public abstract class Shape {
    //Composition - implementor
    protected Color color;

    //constructor with implementor as input argument
    public Shape(Color c){
        this.color=c;
    }

    abstract public void applyColor();
}
