


Creational Design Patterns

|-> Creational Design Pattern provide solution to instantiate a object in the best possible way for specific situations.
Creational Design Patterns are concerned with the way in which objects are created. They reduce complexities and instability by creating objects in a controlled manner.

The new operator is often considered harmful as it scatters objects all over the application. Over time it can become challenging to change an implementation because classes become tightly coupled.

Creational Design Patterns address this issue by decoupling the client entirely from the actual initialization process.

In this article, we’ll discuss four types of Creational Design Pattern:

-- Singleton – Ensures that at most only one instance of an object exists throughout application
-- Factory Method – Creates objects of several related classes without specifying the exact object to be created
-- Abstract Factory – Creates families of related dependent objects
-- Builder – Constructs complex objects using step-by-step approach


Structural Design Pattern

|-> Structural Design Pattern provide different ways to create class structure , for example using inheritance and composition
to create a large object from small object

            --- Adapter Pattern
                Adapter design pattern is one of the structural design pattern and its used so that two unrelated interfaces can work together.
                The object that joins these unrelated interfaces is called an Adapter.
                Adapter pattern allows otherwise incompatible classes to work together by converting the interface of one class into an interface
                expected by the clients.

                Rule of thumb

                --Adapter makes things work after they're designed; Bridge makes them work before they are
                --Bridge is designed up-front to let the abstraction and the implementation vary independently
                  Adapter is retrofitted to make unrelated classes work together.
                --Adapter provides a different interface to its subject.Proxy provides the same interface. Decorative
                  provides enhanced interface
                --Adapter i meant to change the interface of and existing object. Decorative enhances another object without changing
                  its interface. Decorative is thus more transparent to the application than an adapter is. As a consequence , Decorative
                  supports recursive composition, which isn't possible with pure Adapters.
                --Facade defines a new interface, whereas Adapter reuses an old interface. Remember that Adapter makes two existing
                  interfaces work together as opposed to defining an entirely new one.

            --- Composite Pattern
                Composes objects into a tree structure to represent whole-part hierarchies. Composite lets clients treat individual
                objects and composition of objects uniformly.

                Composite Pattern consists of following objects.

                Base component - Base component is the interface for all objects in the composition, client program uses base component
                to work with the objects in the composition. It can be an interface or an abstract class with some methods common to all
                the objects.
                Leaf - Defines the behaviour for the elements in the composition. It is the building block for the composition and implements
                base component. It dosen't have references to other Components.
                Composite - It consists of leaf elements and implements the operations in base component.

                At the heart of this pattern is the ability for a client to perform operations on an object without needing to know that
                there are many objects inside.

                Composite dosen't force you to treat all Components as Composites. It merely tells you to put all operations that you want to treat
                "uniformly" in the Component class. If add, remove, and similar operations cannot or must not be treated uniformly then do not put
                them in the Component base class.

            --- Proxy Pattern
                Proxy pattern intents to provide a surrogate or placeholder for another object to control access to it. The definition itself is very
                clear and proxy pattern is used when we want to provide controlled access of a functionality.

                There are four common situations in which the Proxy pattern is applicable

                1. A virtual proxy is a placeholder for expensive to create objects. The real object is only created when client first request
                   /access the object

                2. A remote proxy provides a local representative for an object that resides in a different address space. This is what the stub
                   in RPC and COBRA provides

                3. A protective proxy controls access to a sensitive master object. The surrogate object checks that the caller has the access
                   permissions required to forwarding the request.

                4. A smart proxy interposes additional actions when an object is accessed . Typically uses include :

                    o Counting the number of references to the real object so that it can be freed automatically when there are no more
                      references
                    o Loading a persistent object into memory when it is first referenced
                    o Checking that the real object is locked before it is accessed to ensure that no other
                      objet can change it.


            --- Flyweight Pattern
                Flyweight pattern is used when we need to create a lot of Objects of class. Since every object consumes memory space
                that can be crucial for low memory devices, such as mobile devices or embedded systems. Flyweight design pattern can be
                applied to reduce the load on memory by sharing objects.

                To apply the flyweight pattern we need to divide Object property into intrinsic and extrinsic properties. Intrinsic
                properties make object unique whereas extrinsic properties are set by client code and used to perform different operations.

                o Ensure that object overhead is an issue needing attention, and , the client of the class is able and willing to absorb responsibility realignment
                o Divide the target class's state into: shareable state and non-shareable state
                0 Remove the non-shareable state from class attributes and add it the calling argument list of affected methods
                o Create Factory that can cache and reuse existing class instances.
                o The client must use the factory instead of the new operator to request objects
                o The client must look-up or compute the non-shareable state, and supply that state to class methods.

                Thumb Rules

                Whereas Flyweight shows how to make a lots of little objects , Facade shows how to make a single object
                represent an entire subsystem
                Flyweight is often combined with Composite to implement shared leaf nodes
                Terminal symbols within Interpreters abstract syntax tree can be shared with Flyweight
                Flyweight explain when and how state objects can be shared

            --- Facade Pattern

            --- Decorator Pattern
























