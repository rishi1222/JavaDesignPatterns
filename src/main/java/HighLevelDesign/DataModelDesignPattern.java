package HighLevelDesign;
/*
* DOMAIN DEPENDENT DESIGN is about trying to make your software a model of real world system or process. In using DDD, you
* are meant to work closely with a domain expert who can explain how the real-world systems work
* . For example, if you are developing a system that handles placing of bets on horse races
* your domain expert might be an experienced book maker
*
* Between yourself and the domain expert you build an ubiquitous language (UL) which is basically a conceptual
* description of the system. The idea is that you should be able to write down what the system does in a way that the domain
* expert can read it and verify that it is correct. I betting example , the ubiquitous language would include the definition
* of words such as 'race' , 'bet' , 'odds' and so on
*
* The concepts described by UL will form the basis of your object oriented design . DDD provides some clear guidance how the
* your objects should interact , and helps you divide your objects in the following categories
*
* Value Objects which represents a value that might have sub-parts (for example a date may have a day , month and year)
* ------------
*
* DrawBack
*
*The obvious drawback to value added objects is that it leads to creation a large number of classes , and objects which are
* immutable this may affect the performance
*
* Entities
* --------
*
* Which are objects with identity. For example each Customer object has its own identity , so we know that two customers
* with the same name are not the same customers
*
* Aggregate roots - are objects which own other objects. This is complex concept and works on the basis that there are some
* objects that dont make sense unless they have a owner. For example Order line object dosent make sense without an Order to
* belong to so we say that the Order is the aggregate root and Order Line objects can only be manipulated via methods in the
* Order Object.
*
* DDD also recomends several Patterns
*
* Repository a pattern for persistence (saving and loading you data , typically to/from a database)
* Factory a pattern for Object Creation
* Service a pattern for creating objects that manipulate you main domain objects without being a part
* of a domain themselves.
*
* */

public class DataModelDesignPattern {
}
