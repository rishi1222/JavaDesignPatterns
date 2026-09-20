package BehaviouralDesignPattern.CommandDesignPattern;

import BehaviouralDesignPattern.CommandDesignPattern.CommandClasses.CloseFileCommand;
import BehaviouralDesignPattern.CommandDesignPattern.CommandClasses.OpenFileCommand;
import BehaviouralDesignPattern.CommandDesignPattern.CommandClasses.WriteFileCommand;
import BehaviouralDesignPattern.CommandDesignPattern.InvokerClass.FileInvoker;
import BehaviouralDesignPattern.CommandDesignPattern.RecieverClasses.FileSystemReceiver;

/**
 * Created by rishikapoor on 18/12/2017.
 */
public class FileSystemClient {

    public static void main(String[] args) {
        //Creating the receiver object
        FileSystemReceiver fs = FileSystemReceiverUtil.getUnderlyingFileSystem();

        //creating command and associating with receiver
        OpenFileCommand openFileCommand = new OpenFileCommand(fs);

        //Creating invoker and associating with Command
        FileInvoker file = new FileInvoker(openFileCommand);

        //perform action on invoker object
        file.execute();

        WriteFileCommand writeFileCommand = new WriteFileCommand(fs);
        file = new FileInvoker(writeFileCommand);
        file.execute();

        CloseFileCommand closeFileCommand = new CloseFileCommand(fs);
        file = new FileInvoker(closeFileCommand);
        file.execute();
    }

}
