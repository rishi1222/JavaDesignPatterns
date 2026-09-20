package CompositionVsAggregation.Composition;

/**
 * Created by rishikapoor on 05/01/2017.
 */


/*
In the case of composition, the Engine is completely encapsulated by the Car. There is no way for the outside world
to get a reference to the Engine. The Engine lives and dies with the car.
Encapsulation solves problem at implementation level can be achieved by Declaring all the variables in the class as private
and writing public methods in the class to set and get the values of variables
In abstraction, problems are solved at the design or interface level.
Encapsulation leads to Abstraction

*/




public class CompositionCar {

    private final Engine engine;

    CompositionCar(EngineSpecs specs) {
        engine = new Engine(specs);
    }

    void move() {
        engine.work();
    }
}
