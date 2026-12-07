package CreationalDesignPattern.PrototypePattern;

import java.util.List;

/**
 * Created by rishikapoor on 12/12/2016.
 */

//Prototype pattern is used when the Object creation is a costly affair and requires a lot of time and resources and you have a similar object already existing
//So this pattern provides a mechanism to copy the original object to a new object and modify it according to our needs. This pattern uses java cloning to copy the object
//Prototype design pattern mandates that the object which you are copying should provide the copying feature. It should not be done by any other class. However whether to
// use shallow or deep copy of the Object properties depends on the requirements and design decision.

public class PrototypePatternTest {

    public static void main(String[] args) throws CloneNotSupportedException {
        Employees emps = new Employees();
        emps.loadData();

        //Use the clone method to get the Employee object
        Employees empsNew = (Employees) emps.clone();
        Employees empsNew1 = (Employees) emps.clone();
        List<String> list = empsNew.getEmpList();
        list.add("John");
        List<String> list1 = empsNew1.getEmpList();
        list1.remove("Pankaj");

        System.out.println("emps List: "+emps.getEmpList());
        System.out.println("empsNew List: "+list);
        System.out.println("empsNew1 List: "+list1);
    }

}
