/**
 * Created by rishikapoor on 13/03/2017.
 * Decorator Pattern
 *  Decorator pattern is is used to modify the functionality of an object at runtime. At the same time other instances of the same class will not be affected
 *  by this, so individual object gets the modified behaviour. Decorator pattern is one of the structural design pattern (such as Adapter Design Pattern,
 *  Bridge Design Pattern, Composite Pattern) and uses abstract classes or interface with composition to implement.
 *
 * We use inheritance or composition to extend the behaviour of an object but this is done at compile time and is applicable to all the instances of the class.
 *
 *
 * Attach additional responsibilities to an object dynamically. Decorator provide a flexible alternative to subclassing for extending functionality
 *
 * Rule of the Thumb
 * Adapter provides a different interface to its subject. Proxy provides the same interface . Decorator provides an enhanced interface
 * Adapter changes an ojects interface , Decorator enhances an objects responsibilities
 * Composite and Decorative have similar structure diagrams , reflecting the fact that both rely on recursive composition to organize an open-ended number of objects
 * Decorator and Proxy have different purposes but similar structures. Both describe how to provide a level of indirection to another object,
 * and the implementations keep a reference to the object to which they forward requests.
 *
 */

package StructuralDesignPattern.Decorator;