package BehaviouralDesignPattern.StrategyPattern.Authentication;

import java.util.List;
import java.util.Map;

public class ApiKeyAuth implements Authentication {

    private final String location;
    private final String paraName;
    private String apiKey;
    private String apiKeyPrefix;

    public ApiKeyAuth(String location, String paraName) {
        this.location = location;
        this.paraName = paraName;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public void setApiKeyPrefix(String apiKeyPrefix) {
        this.apiKeyPrefix = apiKeyPrefix;
    }

    @Override
    public void applyToParams(List<Pair> queryParams, Map<String, String> headerParams) {
        if (apiKey == null) {
            return;
        }
        String value;
        if (apiKeyPrefix != null) {
            value = apiKeyPrefix + " " + apiKey;
        } else {
            value = apiKey;
        }
        if ("query".equals(location)) {
            queryParams.add(new Pair(paraName, value));
        } else if ("header".equals(location)) {
            headerParams.put(paraName, value);
        }
    }
}