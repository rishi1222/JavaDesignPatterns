/**
 * Created by rishikapoor on 27/02/2017.
 */
package CreationalDesignPattern.singleton;

/**
 * Java Singleton Pattern
 * To implement Singleton pattern, we have different approaches but all of them have following common concepts.
 *
 * 1) Private constructor to restrict instantiations of the class from others classes
 * 2) Private static variable of the same class that is the only instance of the class
 * 3) Public static method that returns the instance of the class, this is the global access point for outer world to get the
 * instance of the singleton class
 *
 * Types of Singleton PAttern
 * 1) Eager initialization
 *      In eager initialization , the instance of Singleton Class is created at the time of class loading,
 *      this is the easiest
 *      method to create a singleton class but it has a drawback that instance is created even though
 *      client application might not be using it.
 * 2) Static Block Initialization
 *      Static block initialization implementation is similar to eager initialization except that INSTANCE of class is created in the static block
 *      that provides option of exception handling
 * 3) Lazy Initialization
 *      Lazy initialization method to implement singleton pattern creates the INSTANCE in the global access method
 * 4) Thread Safe Singleton
 *      The easier way to create a thread-safe singlton class is to make the global access method synchronized.
 * 5) Bill Pugh Singleton Implementation
 *      Prior to Java 5 java memory model had a lot of issues and above approaches used to fail certain scenarios where too many thread try to get the instances
 *      of Singleton class using a INNER STATIC HELPER CLASS.
 * 6) EnumSingleton Pattern
 *
 */