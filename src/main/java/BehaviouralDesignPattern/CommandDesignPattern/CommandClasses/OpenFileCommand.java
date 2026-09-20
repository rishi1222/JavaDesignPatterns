package BehaviouralDesignPattern.CommandDesignPattern.CommandClasses;

import BehaviouralDesignPattern.CommandDesignPattern.RecieverClasses.FileSystemReceiver;

/**
 * Created by rishikapoor on 18/12/2017.
 */
public class OpenFileCommand implements Command {

    private FileSystemReceiver fileSystem;

    public OpenFileCommand(FileSystemReceiver fs){
        this.fileSystem=fs;
    }
    @Override
    public void execute() {
        //open command is forwarding request to openFile method
        this.fileSystem.openFile();
    }

}
