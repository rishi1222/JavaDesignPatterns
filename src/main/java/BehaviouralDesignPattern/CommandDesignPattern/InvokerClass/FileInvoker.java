package BehaviouralDesignPattern.CommandDesignPattern.InvokerClass;

import BehaviouralDesignPattern.CommandDesignPattern.CommandClasses.Command;

/**
 * Created by rishikapoor on 18/12/2017.
 */
public class FileInvoker {

    public Command command;

    public FileInvoker(Command c){
        this.command=c;
    }

    public void execute(){
        this.command.execute();
    }
}
