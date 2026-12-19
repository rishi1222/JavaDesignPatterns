package BehaviouralDesignPattern.StrategyPattern.Authentication;

import java.util.HashMap;
import java.util.Map;

public class AuthenticationTest {

    public static  void main(String[] args){

        Map<String, Authentication> authentications = new HashMap<>();
        authentications.put("basic", new HttpBasicAuth());
        authentications.put("api_key",new ApiKeyAuth("header","api_key"));
        authentications.put("bearerAuth", new OAuth());

        for(String authName : authentications.keySet()){
            Authentication auth = authentications.get(authName);
            IO.println(auth.getClass());
        }
    }
}
