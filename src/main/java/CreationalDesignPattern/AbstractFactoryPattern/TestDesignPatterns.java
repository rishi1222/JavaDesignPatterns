package CreationalDesignPattern.AbstractFactoryPattern;

/**
 * Created by rishikapoor on 09/12/2016.
 */

//Abstract Factory Pattern is similar to Factory Pattern and its factory of factories. If you are familiar with factory design pattern in java, you will
//notice that we have a single Factory class that returns the different sub-classes based on the input provided and factory class uses if-else or switch
//statement to achieve this. In Abstract Factory pattern we get rid of if-else block and have a factory class for each sub-class and then an Abstract Factory Class
//that will return the sub-class based on the input factory class.
public class TestDesignPatterns {

    public static void main(String[] args) {
        testAbstractFactory();
    }

    private static void testAbstractFactory() {
        Computer pc = ComputerFactory.getComputer(new PCFactory("2 GB","500 GB","2.4 GHz"));
        Computer server = ComputerFactory.getComputer(new ServerFactory("16 GB","1 TB","2.9 GHz"));
        System.out.println("AbstractFactory PC Config::"+pc);
        System.out.println("AbstractFactory Server Config::"+server);
    }
}
