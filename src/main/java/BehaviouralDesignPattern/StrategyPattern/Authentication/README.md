# Authentication Examples: Pattern Analysis

## Conclusion

The clearest design pattern represented by these classes is **Strategy** (or, more precisely, a Strategy-like structure that is not fully wired into a client yet). `Authentication` defines a common operation, while `HttpBasicAuth`, `ApiKeyAuth`, and `OAuth` provide different ways to apply authentication data to request parameters. A caller could use any implementation through the `Authentication` interface instead of containing the details of each authentication scheme itself.

Despite the parent directory's name, these classes do **not** currently implement the Factory pattern. There is no factory class or method that decides which authentication object to create and encapsulates that creation. `AuthenticationTest` constructs each implementation directly and stores it in a map.

## Classes and their roles

- **`Authentication`** — the shared interface. Its `applyToParams` method gives callers one operation for applying authentication to query parameters and headers.
- **`HttpBasicAuth`** — holds a username and password and, when either is set, writes an HTTP Basic credential to the `Authorization` header using OkHttp's `Credentials.basic` method. A missing username or password is passed as an empty string.
- **`ApiKeyAuth`** — holds an API key, its parameter name, and a location. It adds the key to the query parameters when the location is `"query"`, or to the headers when it is `"header"`. An optional prefix is prepended to the key.
- **`OAuth`** — holds an access token and writes it as a bearer token in the `Authorization` header when a token is present.
- **`Pair`** — a small helper for representing a query-parameter name and value. It ignores `null` or blank constructor values, leaving the corresponding field as an empty string; it is not itself an authentication strategy or a factory.
- **`AuthenticationTest`** — creates a map from names to the three authentication implementations. It retrieves each value in a loop but does not configure credentials, call `applyToParams`, or otherwise exercise the implementations.

## Why Strategy is the best fit

The core evidence is the shared interface and the alternative implementations:

1. The request-building code can depend on `Authentication` rather than on a particular authentication class.
2. Each implementation encapsulates a different authentication procedure behind the same `applyToParams` operation.
3. The implementation can be selected by the caller or configuration, and the same caller can work with different strategies polymorphically.

This is the motivation behind Strategy: keep interchangeable behavior in separate implementations and make it possible to choose among them without putting every behavior into one large conditional. The current folder has the interchangeable classes, but it does not show a complete client/context that invokes the chosen strategy. `AuthenticationTest` only populates the map, so this is a structural demonstration rather than a working end-to-end example of strategy selection.

## Why it is not Factory here

A Factory pattern would put object creation behind a factory interface, method, or class—for example, a method that receives an authentication type and returns the corresponding configured `Authentication`. Here, `AuthenticationTest` directly calls constructors such as `new HttpBasicAuth()` and `new ApiKeyAuth(...)`. The map is a manually populated registry of instances; by itself, it does not make the code a Factory pattern.

## Current behavior and limitations

- `applyToParams` updates the supplied query-parameter list or header map; these classes do not send a request or validate credentials.
- `ApiKeyAuth` recognizes only the exact, case-sensitive location strings `"query"` and `"header"`. An unrecognized location silently adds nothing.
- `HttpBasicAuth` returns without adding a header only when both username and password are `null`; if either is set, the other is treated as an empty string.
- `OAuth` adds the `Authorization` header only when its access token is non-null. An empty string is still considered present.
- The example does not demonstrate how a caller selects a strategy based on configuration or how the resulting parameters are used.

To make the demonstration complete, a caller could choose an `Authentication` instance, set its credentials, call `applyToParams` with a query list and header map, and pass those values to a request builder. A separate factory could be added if centralized creation is also a requirement, but that would be an additional pattern rather than what these classes currently implement.