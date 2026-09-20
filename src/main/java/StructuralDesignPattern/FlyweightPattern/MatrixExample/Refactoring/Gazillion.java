package StructuralDesignPattern.FlyweightPattern.MatrixExample.Refactoring;

/**
 * Created by rishikapoor on 09/01/2017.
 */
class Gazillion {
    private int row;
    public Gazillion( int theRow ) {
        row = theRow;
        System.out.println( "ctor: " + row );
    }
    void report( int theCol ) {
        System.out.print( " " + row + theCol );
    }  }
