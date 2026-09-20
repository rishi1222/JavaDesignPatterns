/**
 * Created by rishikapoor on 07/11/2017.
 * The Bridge Pattern design is used to separate a class's interface from its implementation so you can vary or replace the implementation without changing the client code.
 * If two base classes have no overlapping methods or data they are said to be independent of, or orthogonal to each other. Orthogonal in the sense means that two classes
 * operate in different dimensions and do not interfere with each other in any way. The same derived class may inherit such classes with no difficulty.
 * Decompose the component's interface and implementation into orthogonal class hierarchies. The interface class contains a pointer to the abstract implementation class.
 * This pointer is initialized with an instance of a concrete implementation class, but all subsequent interaction from the interface class to the implementation class is
 * limited to the abstraction maintained in the implementation base class.
 */
package StructuralDesignPattern.BridgePattern;



