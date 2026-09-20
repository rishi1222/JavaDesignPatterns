package StructuralDesignPattern.FlyweightPattern;
/*

The Flyweight Design Pattern is a structural design pattern used to reduce memory usage by sharing common object data among multiple objects. It is especially useful when an application needs to create a large number of similar objects. By reusing existing objects, it improves performance and memory efficiency.

Separates object data into intrinsic (shared) and extrinsic (unique) states, allowing common data to be reused efficiently.
Stores shared data centrally, improving memory usage and performance in applications with many similar objects.
Example: Consider a game development system where thousands of objects like trees, bullets, or enemies are created. Instead of creating a new object every time, the game reuses shared objects (like tree models or bullet shapes). Only unique data such as position, speed, or health is stored separately. This reduces memory usage and improves performance.
 */