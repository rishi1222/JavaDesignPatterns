package BehaviouralDesignPattern.CommandDesignPattern;

import BehaviouralDesignPattern.CommandDesignPattern.RecieverClasses.FileSystemReceiver;
import BehaviouralDesignPattern.CommandDesignPattern.RecieverClasses.UnixFileSystemReceiver;
import BehaviouralDesignPattern.CommandDesignPattern.RecieverClasses.WindowsFileSystemReceiver;

/**
 * Created by rishikapoor on 18/12/2017.
 */
public class FileSystemReceiverUtil {

    public static FileSystemReceiver getUnderlyingFileSystem(){
        String osName = System.getProperty("os.name");
        System.out.println("Underlying OS is:"+osName);
        if(osName.contains("Windows")){
            return new WindowsFileSystemReceiver();
        }else{
            return new UnixFileSystemReceiver();
        }
    }

}
