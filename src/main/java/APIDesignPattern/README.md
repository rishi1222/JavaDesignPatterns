# API Design Pattern Examples

This package contains four small, runnable examples of common API design approaches. They run locally and use only the Java standard library; they do not start an HTTP server or make network requests.

## API interaction: pagination

`APIInteractionPattern` demonstrates offset-and-limit pagination. Its `paginate(items, offset, limit)` method returns a copy of the requested page, rejects a negative offset or non-positive limit, and returns an empty list when the offset is beyond the available items. The `main` method requests two products beginning at offset one.

## API mediation: gateway routing

`APIMediationPattern` acts as a minimal in-process API gateway. Callers register a path with a service function, then submit a path and request string; the gateway forwards the request to the matching service. Duplicate registrations, invalid paths, and unknown routes are rejected rather than silently ignored.

## API security: bearer key

`APISecurityPattern` checks an `Authorization` header of the form `Bearer <key>` against a configured key. It uses a constant-time byte comparison for the key check and demonstrates both accepted and rejected credentials. This is an instructional check, not a complete authentication system: real services also need secure secret storage, transport security, key rotation, authorization rules, and appropriate rate limiting.

## API service implementation: cached repository lookup

`APIServiceImplementationPattern` exposes a product lookup backed by an injected `ProductRepository`. Successful lookups are cached so a repeated request avoids another repository call; missing products and invalid identifiers are reported. The in-memory cache is deliberately simple and does not provide production concerns such as expiration, size limits, or concurrent access guarantees.

## Running the examples

Compile the project, then run each class from the project root:

```shell
mvn package
java -cp target/classes APIDesignPattern.APIInteractionPattern
java -cp target/classes APIDesignPattern.APIMediationPattern
java -cp target/classes APIDesignPattern.APISecurityPattern
java -cp target/classes APIDesignPattern.APIServiceImplementationPattern
```

The examples illustrate separate API design concerns: how clients request data, how requests are routed, how credentials are checked, and how an API-facing service can apply an implementation technique such as caching.