package BehaviouralDesignPattern.CommandDesignPattern.CommandClasses;

import BehaviouralDesignPattern.CommandDesignPattern.RecieverClasses.FileSystemReceiver;

/**
 * Created by rishikapoor on 18/12/2017.
 */
public class WriteFileCommand implements Command {

    private FileSystemReceiver fileSystem;

    public WriteFileCommand(FileSystemReceiver fs){
        this.fileSystem=fs;
    }
    @Override
    public void execute() {
        this.fileSystem.writeFile();
    }

}
