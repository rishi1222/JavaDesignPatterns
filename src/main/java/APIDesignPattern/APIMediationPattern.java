package APIDesignPattern;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

public class APIMediationPattern {

    private final Map<String, Function<String, String>> routes = new HashMap<>();

    public void addRoute(String path, Function<String, String> service) {
        Objects.requireNonNull(path, "path must not be null");
        Objects.requireNonNull(service, "service must not be null");
        if (!path.startsWith("/") || path.length() == 1) {
            throw new IllegalArgumentException("path must be a named absolute path");
        }
        if (routes.putIfAbsent(path, service) != null) {
            throw new IllegalArgumentException("A route is already registered for " + path);
        }
    }

    public String route(String path, String request) {
        Objects.requireNonNull(path, "path must not be null");
        Objects.requireNonNull(request, "request must not be null");
        Function<String, String> service = routes.get(path);
        if (service == null) {
            throw new IllegalArgumentException("No service is registered for " + path);
        }
        return service.apply(request);
    }

    public static void main(String[] args) {
        APIMediationPattern gateway = new APIMediationPattern();
        gateway.addRoute("/catalog", request -> "Catalog service received: " + request);
        gateway.addRoute("/orders", request -> "Order service received: " + request);

        System.out.println(gateway.route("/catalog", "list products"));
        System.out.println(gateway.route("/orders", "create order"));
    }
}
