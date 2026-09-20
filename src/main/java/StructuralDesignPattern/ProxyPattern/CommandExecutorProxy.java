package StructuralDesignPattern.ProxyPattern;

/**
 * Created by rishikapoor on 05/01/2017.
 */
/*
1) Create a wrapper for a remote, or expensive or sensitive target
2) Encapsulate the complexity overhead of the target in the wrapper
3) The client deals with the wrapper
4) The wrapper delegates to the target
5) To support plug-compatibility of the wrapper and target create an interface */


public class CommandExecutorProxy implements CommandExecutor {

    // 1. Create a "wrapper" for a remote,
    // or expensive, or sensitive target
    private boolean isAdmin;
    private CommandExecutor executor;

    public CommandExecutorProxy(String user, String pwd){
        if("Pankaj".equals(user) && "J@urnalD$v".equals(pwd))
        {
            isAdmin=true;
        }
        executor = new CommandExecutorImpl();
    }

    @Override
    public void runCommand(String cmd) throws Exception {
        if(isAdmin){
            executor.runCommand(cmd);
        }else{
            if(cmd.trim().startsWith("rm")){
                throw new Exception("rm command is not allowed for non-admin users.");
            }else{
                executor.runCommand(cmd);
            }
        }
    }

}
