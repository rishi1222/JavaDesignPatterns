# Strategy Pattern Examples

This folder contains two examples of the Strategy pattern. The pattern puts interchangeable behavior behind a common interface so a context can use a selected algorithm without implementing its details itself. The sorting example demonstrates switching among strategy objects; the shipping example selects a calculation strategy by input threshold.

## Sorting strategies

### Classes and responsibilities

- `SortingStrategy` defines the common `sort(int[] array)` operation.
- `BubbleSortStrategy`, `MergeSortStrategy`, and `QuickSortStrategy` are interchangeable implementations. Each sorts the provided integer array in place and rejects a `null` array.
- `SortingContext` stores a `SortingStrategy`, delegates `performSort` to it, and allows the strategy to be replaced with `setSortingStrategy`.
- `Client` creates the context, runs it with a bubble-sort strategy, then switches to merge sort and quick sort.

### Differences and suitable use cases

| Algorithm | Time complexity | Extra space | Stable? | Suitable scenarios |
| --- | --- | --- | --- | --- |
| Bubble sort | Best `O(n)` when already sorted; average/worst `O(n²)` | `O(1)` | Yes | Teaching sorting, or very small/nearly sorted inputs where simplicity matters. Avoid it for large collections. |
| Merge sort | `O(n log n)` best, average, and worst | `O(n)` | Yes | When predictable performance and preserving the relative order of equal-key records matter, and auxiliary memory is available. |
| Quick sort | Average `O(n log n)`; worst `O(n²)` | `O(log n)` stack in this implementation | No | In-memory arrays when fast average performance and low auxiliary memory are priorities; avoid when worst-case time must be guaranteed. |

Bubble sort repeatedly swaps adjacent out-of-order values and stops early if a pass makes no swaps. Merge sort divides the array, sorts each half, and merges the halves; it is stable and has predictable `O(n log n)` time, at the cost of a temporary array. Quick sort partitions values around a pivot (grouping equal values together here) and sorts the remaining partitions in place; it usually needs less auxiliary memory, but its worst-case running time is quadratic. None of these implementations is intended to replace Java's production sorting libraries without considering their guarantees and workload.

`Client.main` sends three arrays through the same context, switching its strategy between calls. Each algorithm changes its input array, and the client prints the sorted result. The context still assumes that a non-null strategy has been supplied.

## Shipping rate strategies

### Classes and responsibilities

- `RateStrategy` is a functional interface whose `calculate` method accepts and returns a `BigDecimal`.
- `ShippingRateCalculator` stores strategies in a `NavigableMap` keyed by lower-bound values. `getRateFor` finds the greatest registered lower bound that is less than or equal to the input, then invokes that strategy.
- `ShippingRate.Main` configures three strategies with lambdas and calls the calculator with example values.

### Configured thresholds and example flow

The configured lower bounds define these ranges: `[0, 10)`, `[10, 50)`, and `[50, +∞)`. Their strategies return a fixed `5.00`, multiply the input by `10.00`, and return a fixed `20.00`, respectively. For example, an input of `5.00` selects the first strategy and returns `5.00`; `25.00` selects the second and returns `250.0000` (`BigDecimal` preserves the operands' decimal scale). A value exactly at a threshold uses the strategy registered at that threshold.

An input below the smallest registered threshold results in `IllegalArgumentException`. The ranges are determined only by lower bounds: the calculator does not validate whether an input is otherwise meaningful, and a missing threshold can cause values to be handled by a strategy over a wider range than intended. Although `addShippingRates` is provided, `Main` populates the public `shippingRates` map directly.

## Pattern takeaways

- A context delegates behavior to a strategy instead of embedding all algorithm choices in conditional logic.
- Strategies can be selected by the client or, as in the shipping example, looked up based on the request value.
- The strategy interface keeps the context decoupled from specific implementations, but the configured strategy objects and their behavior determine the result.
- The shipping calculator depends on correctly configured, ordered thresholds.

### When to use Strategy

Use the pattern when a single task has multiple interchangeable approaches and the choice may vary by caller, configuration, or runtime conditions. For example:

- A checkout flow can delegate payment to card, wallet, or bank-transfer strategies, selected by the customer's choice.
- A file-export service can select ZIP or GZIP compression according to a requested format.
- A notification service can choose email, SMS, or push delivery based on user preferences or message requirements.

In each case, the context relies on a shared operation while each strategy encapsulates one implementation. This keeps algorithm-specific conditionals out of the context and makes another option easier to add. For a one-off choice with no expectation of variation, a separate strategy type may add unnecessary complexity.

Run the examples by executing `BehaviouralDesignPattern.StrategyPattern.Client` and `BehaviouralDesignPattern.StrategyPattern.ShippingRate.Main` after compiling the project.