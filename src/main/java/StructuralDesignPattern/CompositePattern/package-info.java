package StructuralDesignPattern.CompositePattern;

/*
* When we have to create a structure in such a way that the objects in the structure have to be treated in the same
* same way , we can apply composite Design pattern
*
* Example
* A diagram is a structure that consists of Objects such as Circles, Lines and Triangles When we fill the drawing
* colour then all the objects have to be filled with the same colour.
*
* Composite Pattern
* Base Component - Base component is the interface for all objects in the composition , client program uses
* base component to work with objects in the composition. It can be a interface or a base class with some methods
* common to all objects
* Leaf -  Define the behaviour of the elements in the composition.It is the building block of the composition
* and implements the base component. It does not have reference to other components
* Composite - It consists of leaf elements and implements the operations in base component. In our example Drawing
* class is the composite class consisting of leaf classes
* /Notice that composites also implements component and behaves similar to leaf except that it can
//contain group of leaf elements.
*
* Component design pattern leaf implements base component and these are the building block for composite
* We can create multiple leaf objects such as Triangle, Circle etc.
*
* */