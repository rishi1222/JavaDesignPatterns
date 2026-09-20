/**
 * Created by rishikapoor on 09/01/2017.
 */
/**
 * Facade pattern is used to help client applications to easily interact with the system. Suppose we have an application
 * with set of interfaces to use MySQL/Oracle database and to generate different types of reports such as HTML report , PDF report .
 * So we will have different interfaces to work with different types of database. Now a client application can use these interfaces to get the
 * required database connection and generate reports. But when the complexities increases or the interface behaviour names are confusing,
 * client application will find it difficult to manage it. So we can apply Facade pattern here and provide a wrapper interface on top of the
 * existing interface to help client application.
 *
 * Rules of Thumb
 * 1) Facade defines new interface, whereas Adapter uses old interface. Remember that Adapter makes two existing interfaces work together as
 * opposed to defining an entirely new one.
 * 2) Whereas Flyweight shows how to make lots of little objects, Facade shows how to make a single object represent an entire subsystem
 * 3) Mediator is similar to Facade in that it abstracts functionality of exiting classes. Mediator abstracts/centralizes arbitrary communications
 * between colleague objects. It routinely "adds value", and it is known/referenced by the colleague objects. In contrast Facade defines simpler
 * interface to a subsystem, it doesn't add new functionality, and it is known by the subsystem classes
 * 4) Abstract Factory Pattern can be used as an alternative to Facade to hide platform-specific classes.
 * 5) Facade objects are often singleton because only one Facade object is required.
 * 6) Adapter and Facade are both wrappers; but they are different kinds of wrappers. The intent of Facade is to produce a simpler interface,
 * and the intent of Adapter is to design to an existing interface. While Facade routinely wraps multiple objects Adapter wraps single object;
 * Facade could front-end a single complex object and Adapter could wrap several legacy objects.
 */
package StructuralDesignPattern.FacadePattern;