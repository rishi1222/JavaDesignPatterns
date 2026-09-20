package CompositionVsAggregation.Aggregation;

/**
 * Created by rishikapoor on 05/01/2017.
 */

/*
With the aggregation, the car also performs its functions through an Engine, but the Engine is not always an internal part of the Car. Engine may be swapped
or even completely removed. Not only that, but the ouside world can still have a refernce to the engine, and tinker with it regrardless of whether its in the Car.
*/

public class AggregationCar {


    private Engine engine;

    void setEngine(Engine engine) {
        this.engine = engine;
    }

    void move() {
        if (engine != null)
            engine.work();
    }
}
