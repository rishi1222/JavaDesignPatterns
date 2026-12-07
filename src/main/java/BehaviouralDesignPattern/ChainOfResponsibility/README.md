# Chain of Responsibility

This folder contains two examples of the Chain of Responsibility pattern. In this pattern, a request moves through linked objects until one can handle it. Each example uses that idea differently: the ATM passes any remaining amount to the next dispenser, while the shipping calculator passes a volume to the next tier when the current tier does not match.

## ATM currency dispenser

### Classes and responsibilities

- `ATMDispenseChain` creates and links the dispensers in descending denomination order: `$50` → `$20` → `$10`. Its `main` method reads amounts and sends each request to the first dispenser.
- `DispenseChain` defines the common operations for linking a successor and dispensing a `Currency` request.
- `Currency` is the request object; it carries the amount through the chain.
- `Dollar50Dispenser`, `Dollar20Dispenser`, and `Dollar10Dispenser` are the handlers. Each takes as many notes of its denomination as possible, then forwards a non-zero remainder. If the amount is below its denomination, it forwards the unchanged request.

### Request flow

For an input of `80`, the `$50` handler dispenses one note and forwards `30`; the `$20` handler dispenses one note and forwards `10`; the `$10` handler dispenses one note. The request starts at the first handler, and the caller does not need to decide which dispenser handles each part.

The input loop rejects amounts that are not multiples of `10`, since the chain has no smaller denomination. It does not, however, validate that the amount is positive: zero and negative multiples of ten pass that check but can reach the final dispenser without a successor and fail. The example is intended for positive multiples of ten.

## Shipping rate calculator

### Classes and responsibilities

- `RateTierHandler` stores a lower bound, an optional exclusive upper bound, a `RateStrategy`, and a reference to the next handler. It calculates the result when its tier matches, otherwise delegates to the next handler.
- `RateStrategy` is a functional interface for the calculation applied by a matching tier. In this example it receives the volume, despite its parameter being named `shippingCost` in the interface declaration.
- `Main` creates and links three tiers, then submits sample volumes to the first tier.

### Configured tiers and flow

Each tier includes its lower bound and excludes its upper bound:

| Volume range | Strategy in `Main` |
| --- | --- |
| `[0, 10)` | Return the fixed rate `5.00` |
| `[10, 50)` | Multiply the volume by `10.00` |
| `[50, +∞)` | Return the fixed rate `20.00` |

For example, `5.00` matches the first tier and returns `5.00`; `25.00` matches the second tier and returns `250` (represented with `BigDecimal` scale as `250.0000`). A value exactly equal to `10.00` belongs to the second tier, and `50.00` belongs to the third. If no tier matches and there is no next handler, `handle` throws `IllegalStateException`. Negative volumes are rejected, and `null` volumes are rejected as well.

## Pattern takeaways

- The caller submits a request to the head of the chain instead of selecting a concrete handler.
- Each handler decides whether to act, delegate, or (in the ATM example) forward the remaining part of a request.
- The order and completeness of the chain matter. The ATM relies on its configured final denomination; the shipping example relies on its tiers covering the valid input range.
- This pattern is useful when responsibility can be decided by a sequence of handlers or rules. It also means an incomplete or misconfigured chain can leave a request unhandled.

## Practical scenarios for Chain of Responsibility

- **Web request middleware:** pass a request through authentication, authorization, rate-limiting, and logging handlers. A handler can reject the request early or pass it to the next check; a successful request continues to the application.
- **Customer support escalation:** route a ticket from a frontline agent to a specialist and then to a manager when its category, severity, or unresolved status requires escalation.
- **Approval workflows:** send an expense or purchase request through approval limits. A handler approves requests within its authority or forwards larger requests to the next approver.
- **Input validation:** process form or API input through handlers for required fields, format, business rules, and authorization, stopping when a check fails.
- **Event or command dispatch:** offer a message to handlers in sequence when the responsible component is determined at runtime or when handlers should be able to decline and let another handler try.

Use this pattern when a request can be handled, rejected, or escalated by an ordered set of independent handlers, and callers should not need to know which handler takes responsibility. It is less suitable when every step must always run in a fixed workflow, or when the chain's order and outcome would be clearer as a direct function call or an explicit routing table. The scenarios above are common applications of the pattern; the examples in this folder specifically demonstrate ATM dispensing and shipping-rate tiers.

To try the examples, run `ATMDispenseChain.main` for the interactive ATM example or `ShippingRateCalculator.Main.main` for the shipping-rate example.