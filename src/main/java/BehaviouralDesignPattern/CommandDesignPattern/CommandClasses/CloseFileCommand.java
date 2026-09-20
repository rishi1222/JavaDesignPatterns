package BehaviouralDesignPattern.CommandDesignPattern.CommandClasses;

import BehaviouralDesignPattern.CommandDesignPattern.RecieverClasses.FileSystemReceiver;

/**
 * Created by rishikapoor on 18/12/2017.
 */
public class CloseFileCommand implements Command {

    private FileSystemReceiver fileSystem;

    public CloseFileCommand(FileSystemReceiver fs){
        this.fileSystem=fs;
    }
    @Override
    public void execute() {
        this.fileSystem.closeFile();
    }

}
