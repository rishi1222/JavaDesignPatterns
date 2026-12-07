package BehaviouralDesignPattern.ChainOfResponsibility.ShippingRateCalculator;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        RateTierHandler tier1 = new RateTierHandler(
                BigDecimal.ZERO,
                new BigDecimal("10.00"),
                volume -> new BigDecimal("5.00")
        );

        RateTierHandler tier2 = new RateTierHandler(
                new BigDecimal("10.00"),
                new BigDecimal("50.00"),
                volume -> volume.multiply(new BigDecimal("10.00"))
        );

        RateTierHandler tier3 = new RateTierHandler(
                new BigDecimal("50.00"),
                null,
                volume -> new BigDecimal("20.00")
        );

        tier1.setNext(tier2).setNext(tier3);

        System.out.println(tier1.handle(new BigDecimal("5.00")));  // 5.00
        System.out.println(tier1.handle(new BigDecimal("25.00"))); // 250.00
    }
}
