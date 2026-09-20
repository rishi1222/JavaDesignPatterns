package StructuralDesignPattern.Adaptor.LineExample;

/**
 * Created by rishikapoor on 04/01/2017.
 */
class LegacyRectangle
{
    public void draw(int x, int y, int w, int h)
    {
        System.out.println("rectangle at (" + x + ',' + y + ") with width " + w
                + " and height " + h);
    }
}
