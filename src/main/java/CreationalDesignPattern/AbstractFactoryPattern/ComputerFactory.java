package CreationalDesignPattern.AbstractFactoryPattern;

/**
 * Created by rishikapoor on 09/12/2016.
 */
public class ComputerFactory {

    public static Computer getComputer(ComputerAbstractFactory factory){
        return factory.createComputer();
    }
}
