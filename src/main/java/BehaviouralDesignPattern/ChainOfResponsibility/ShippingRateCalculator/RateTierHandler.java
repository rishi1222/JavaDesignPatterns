package BehaviouralDesignPattern.ChainOfResponsibility.ShippingRateCalculator;

import java.math.BigDecimal;
import java.util.Objects;

public class RateTierHandler {
    private final BigDecimal lowerBound;
    private final BigDecimal upperBoundExclusive; // null means unbounded above
    private final RateStrategy rateStrategy;
    private RateTierHandler next;

    public RateTierHandler(
            BigDecimal lowerBound,
            BigDecimal upperBoundExclusive,
            RateStrategy rateStrategy
    ) {
        this.lowerBound = Objects.requireNonNull(lowerBound, "lowerBound must not be null");
        this.upperBoundExclusive = upperBoundExclusive;
        this.rateStrategy = Objects.requireNonNull(rateStrategy, "rateStrategy must not be null");
    }

    public RateTierHandler setNext(RateTierHandler next) {
        this.next = next;
        return next;
    }

    public BigDecimal handle(BigDecimal volume) {
        Objects.requireNonNull(volume, "volume must not be null");
        if (volume.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Volume cannot be negative: " + volume);
        }

        boolean matchesLower = volume.compareTo(lowerBound) >= 0;
        boolean matchesUpper = upperBoundExclusive == null
                || volume.compareTo(upperBoundExclusive) < 0;

        if (matchesLower && matchesUpper) {
            return rateStrategy.calculate(volume);
        }

        if (next != null) {
            return next.handle(volume);
        }

        throw new IllegalStateException("No matching shipping tier found for volume: " + volume);
    }
}