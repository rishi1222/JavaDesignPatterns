### What is a design pattern ?
A design pattern is a reusable solution to a common software design problem.
It provides s proven way to organize classes and objects without giving a complete
program.

### Why Design Patterns are needed ?
Large applications often become difficult to modify when classes are tightly connected or when the same design problems are solved repeatedly.

Design patterns help developers create software that is easier to:

    understand
    modify
    extend
    test

'**Reusability**'
A proven design solution can be reused in different applications.
For example, a pattern used to manage object creation in one application can also be applied in another application with similar requirements.

'**Loose Coupling**'
Loose coupling means one component depends as little as possible on the internal implementation of another component.
This makes it easier to replace or modify one component without affecting the entire application.

'**Maintainability**'
Design patterns provide a clear and consistent structure.
As a result:
bugs are easier to locate
changes are easier to make
new features can be added with less modification to existing code

### Creational Design Patterns

Creational Design Pattern provide solution to instantiate a object in the best possible way for specific situations.
Creational Design Patterns are concerned with the way in which objects are created. They reduce complexities and instability
by creating objects in a controlled manner.
The new operator is often considered harmful as it scatters objects all over the application. Over time it can become challenging 
to change an implementation because classes become tightly coupled.

Creational Design Patterns address this issue by decoupling the client entirely from the actual initialization process.

In this article, we’ll discuss four types of Creational Design Pattern:

            --- Singleton
                Ensures that at most only one instance of an object exists throughout application
                A Basic Singleton Class Requires THREE things:
                1) Private Constructor(). This prevents other classes instantiating a new Object of this class.
                2) Static Instance.
                3) Public Access Method.
                All the singleton patterns fail in a multithread environment except for Bill Pugh Singleton. It is a supprior way to
                instantiate a singleton object as it does not uses Synchronized keyword and still can be used in Multi Thread Environment.
            --- Factory Method
                Creates objects of several related classes without specifying the exact object to be created
            --- Abstract Factory
                Creates families of related dependent objects
            --- Builder
                Constructs complex objects using step-by-step approach


### Structural Design Pattern

Structural Design Pattern provide different ways to create class structure , for example using inheritance and composition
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

                     Counting the number of references to the real object so that it can be freed automatically when there are no more
                      references
                     Loading a persistent object into memory when it is first referenced
                     Checking that the real object is locked before it is accessed to ensure that no other
                      objet can change it.


            --- Flyweight Pattern
                Flyweight pattern is used when we need to create a lot of Objects of class. Since every object consumes memory space
                that can be crucial for low memory devices, such as mobile devices or embedded systems. Flyweight design pattern can be
                applied to reduce the load on memory by sharing objects.

                To apply the flyweight pattern we need to divide Object property into intrinsic and extrinsic properties. 
                Intrinsic properties make object unique whereas extrinsic properties are set by client code and used to 
                perform different operations.

                Ensure that object overhead is an issue needing attention, and , the client of the class is able and willing to absorb responsibility realignment
                Divide the target class's state into: shareable state and non-shareable state
                Remove the non-shareable state from class attributes and add it the calling argument list of affected methods
                Create Factory that can cache and reuse existing class instances.
                The client must use the factory instead of the new operator to request objects
                The client must look-up or compute the non-shareable state, and supply that state to class methods.

                **Thumb Rules**

                Whereas Flyweight shows how to make a lots of little objects , Facade shows how to make a single object
                represent an entire subsystem
                Flyweight is often combined with Composite to implement shared leaf nodes
                Terminal symbols within Interpreters abstract syntax tree can be shared with Flyweight
                Flyweight explain when and how state objects can be shared

            --- Facade Pattern
                Simplify access to a complex system.A Facade is used when an easier or simpler interface to an underlying object is desired.[3] 
                Alternatively, an adapter can be used when the wrapper must respect a particular interface and must support polymorphic behavior. 
                A decorator makes it possible to add or alter behavior of an interface at run-time


            --- Decorator Pattern
                Decorator pattern is used to modify the functionality of an object at runtime. At the same time other instances of the same class will not be affected
                by this, so individual object gets the modified behaviour. Decorator pattern is one of the structural design pattern (such as Adapter Design Pattern,
                Bridge Design Pattern, Composite Pattern) and uses abstract classes or interface with composition to implement.

                We use inheritance or composition to extend the behaviour of an object but this is done at compile time and is applicable to all the instances of the class.
                Attach additional responsibilities to an object dynamically. Decorator provide a flexible alternative to subclassing for extending functionality
    
                **Thumb Rules**
                Adapter provides a different interface to its subject. Proxy provides the same interface . Decorator provides an enhanced interface
                Adapter changes an ojects interface , Decorator enhances an objects responsibilities
                Composite and Decorative have similar structure diagrams , reflecting the fact that both rely on recursive composition to organize an open-ended number of objects
                Decorator and Proxy have different purposes but similar structures. Both describe how to provide a level of indirection to another object,
                and the implementations keep a reference to the object to which they forward requests.


### Behavioural Design Pattern

**What is the difference between Structural Design Pattern and Behavioural Design Pattern ?**

Think of behavior as scenarios external to the structures. A certain data structure can "be used" in multiple behaviors/scenarios.
On the other hand think of structure related logic as being internal to the structure. The structure gets affected by various changes 
and executes some actions as a consequence.

That being said we can exemplify with the following:

    --- Structure design patterns will define a weblog by defining its constituents as higher level business objects such as Article/Image/Comment. 
        The constituents are aware of one another and how to connect to each other.
        $image = new Image;
        $image->title = 'Image title';
        $image->url = 'http://example.com/file.ext';
        $image->save(); // will save the image to a DB

        $article->title = 'The title i have set';
        /* $article->url_key = 'the_title_i_have_set'; */
        // this ^^ element of logic will be done automatically by the article
        $article->addImage($image); // will save the connection between the
        // article and the image to DB

    --- Behavior design patterns will define a weblog by its use cases (scenarios) using lower level business objects such as 
        Article/ArticleToImage/Image/ArticleToComment. 
        The business objects are not aware of each other and are "maneuvered" into place by the scenario logic.
        $image = new Image;
        $image->title = 'Image title';
        $image->url = 'http://example.com/file.ext';
        $image->save(); // will save the image to a DB

        $article->title = 'The title i have set';
        $article->url_key = $controller->getURlKey($article->title);
        $article->save(); // saves article to DB

        $article_to_image = new ArticleToImage;
        $article_to_image->article = $article;
        $article_to_image->image = $image;
        $article_to_image->save();

    --- If the storage objects are smart (contain logic) that's structural design. If the storage objects are dumb 
        (they can only store data and transfer it to the DB) you then need a behavioral design to manage them.

'**Domain / data design:**' Decides where data lives and whether data objects hold business rules (rich model vs. anemic model/DTO).

'**Structural patterns:**' Decide how pieces connect and wrap together (interfaces, hierarchies, compositions).

'**Behavioral patterns:**' Decide how responsibilities, events, and control flow move between objects.

The Observer Design Pattern is used when one object needs to automatically notify multiple other objects whenever its state changes.
It creates a one-to-many relationship between objects.
1) The object whose state changes is called the Subject.
2) The objects that receive updates are called Observers.

**Problem it Solves**

Consider a stock price application.
Whenever the stock price changes, multiple components may need to react:
1) Mobile application
2) Web dashboard
3) Email alert service

Without the Observer Pattern, the stock service may directly call every component:






















