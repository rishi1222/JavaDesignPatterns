package StructuralDesignPattern.Adaptor;

/*
* Adaptor Pattern
*
* Adaptor Design pattern is one of the structural design pattern and is used to make two unrelated interfaces to work together.
* The object which joins these unrelated interfaces is called an adapter
*
* The real life example for Adaptor pattern is a mobile charger
* Mobile battery needs 3 volt to charge but normal socket produces 120v or 240v . So the mobile charger works as an adaptor
 * We want to build an adaptor which can produce 3v 120v default and 240v
 *
 * While implementing Adaptor pattern there are two approaches
 * CLass Adaptor - This form uses Java Inheritance and extends the source interface, in our case Socket class
 * Object Adaptor - This form uses Java Composition and Adaptor contains the source object
 *
 * Both these approaches produce same result */