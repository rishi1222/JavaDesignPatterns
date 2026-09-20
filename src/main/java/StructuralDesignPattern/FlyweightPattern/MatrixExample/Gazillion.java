package StructuralDesignPattern.FlyweightPattern.MatrixExample;

/**
 * Created by rishikapoor on 06/01/2017.
 */
class Gazillion {
    private static int num = 0;
    private int        row, col;
    public Gazillion( int maxPerRow ) {
        row = num / maxPerRow;
        col = num % maxPerRow;
        num++;
    }
    void report() {
        System.out.print( " " + row + col );
    }
}
