package StructuralDesignPattern.FlyweightPattern.ShapeExample;

/**
 * Created by rishikapoor on 06/01/2017.
 */

import java.awt.Color;
import java.awt.Graphics;

public interface Shape {

    public void draw(Graphics g, int x, int y, int width, int height,
                     Color color);
}
