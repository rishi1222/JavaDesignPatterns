# How Do You Decide Which Behavioural Pattern to Use?

You do **not** need to be “smart enough” to spot a pattern immediately. Focusing on the problem’s logic first is a good starting point: patterns are names for recurring design problems, not puzzles you must solve before writing code. Often you understand the solution first and recognize a useful pattern when you notice what might need to change.

## A practical way to decide

1. **Write the plain solution first.** What needs to happen, in what order, and what rules decide the result?
2. **Look for likely change.** Which part might get another option, rule, or participant later?
3. **Ask what is becoming awkward.** Are there growing `if`/`switch` branches, too many direct dependencies, or a request that needs to move through several possible handlers?
4. **Use a pattern only if it makes that awkward part easier to change or understand.** If the straightforward code is clear and unlikely to vary, keep it straightforward.

## A quick map of behavioural patterns

| If the problem is… | Consider… | In plain terms |
| --- | --- | --- |
| Several ways to perform one task, and the choice can vary | **Strategy** | Put each approach behind the same interface and select one. The sorting example in this project switches between sorting algorithms. |
| One change should notify several interested objects | **Observer** | A publisher tells its subscribers when something changes. The weather station example updates its displays. |
| A request should pass through handlers that may handle, reject, or forward it | **Chain of Responsibility** | Try handlers in sequence without the sender choosing the exact handler. The ATM example passes the remaining amount to denomination handlers. |
| An object’s actions depend on its current state, and state-specific branches are taking over | **State** | Represent states separately so behavior changes with the state. |
| A task needs to be queued, logged, retried, or undone | **Command** | Represent an action as an object that can be passed around. |
| The overall process stays fixed, but some steps differ | **Template Method** | Keep the workflow in one place and let subclasses customize selected steps. |
| Many objects are coordinating through complex direct references | **Mediator** | Route their interactions through a coordinator. |

## Distinguishing patterns that can look similar

- **Strategy or State?** Strategy is usually about choosing an approach; State is about behavior changing because the object’s internal state changed.
- **Observer or Chain of Responsibility?** Observer usually notifies *all* interested listeners; a chain gives a request to handlers in sequence, often until one handles it or passes it on.
- **Chain or a normal workflow?** Use a chain when the responsible handler can vary or decline responsibility. If every step must always run in a known order, an explicit workflow may be clearer.

## Example: deciding whether to use Strategy

If you’re building a checkout and first write `if (paymentType == ...)` branches, that’s fine. If you then realize new payment methods keep arriving and the checkout logic is becoming crowded, that is a clue to consider **Strategy**. You don’t have to predict the pattern before solving the basic problem.

A useful habit is to describe the design tension in one sentence before naming a pattern: **“I need to vary ___ without changing ___,”** or **“When ___ changes, these other objects need to know.”** If you can’t identify a real tension, you probably don’t need a pattern yet. Patterns are tools for making change manageable—not a measure of how good a programmer you are.