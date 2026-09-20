package StructuralDesignPattern.ProxyPattern;

import java.io.IOException;

/**
 * Created by rishikapoor on 05/01/2017.
 */
public class CommandExecutorImpl implements CommandExecutor {

    @Override
    public void runCommand(String cmd) throws IOException {
        //some heavy implementation
        Runtime.getRuntime().exec(cmd);
        System.out.println("'" + cmd + "' command executed.");
    }

}
