package APIDesignPattern;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Objects;

public class APISecurityPattern {

    private static final String BEARER_PREFIX = "Bearer ";
    private final byte[] expectedToken;

    public APISecurityPattern(String expectedToken) {
        Objects.requireNonNull(expectedToken, "expectedToken must not be null");
        if (expectedToken.isBlank()) {
            throw new IllegalArgumentException("expectedToken must not be blank");
        }
        this.expectedToken = expectedToken.getBytes(StandardCharsets.UTF_8);
    }

    public boolean isAuthorized(String authorizationHeader) {
        if (authorizationHeader == null
                || !authorizationHeader.regionMatches(true, 0, BEARER_PREFIX, 0, BEARER_PREFIX.length())) {
            return false;
        }

        String token = authorizationHeader.substring(BEARER_PREFIX.length());
        return !token.isBlank()
                && MessageDigest.isEqual(expectedToken, token.getBytes(StandardCharsets.UTF_8));
    }

    public static void main(String[] args) {
        APISecurityPattern security = new APISecurityPattern("demo-api-key");
        System.out.println("Valid key authorized: " + security.isAuthorized("Bearer demo-api-key"));
        System.out.println("Invalid key authorized: " + security.isAuthorized("Bearer wrong-key"));
    }
}
