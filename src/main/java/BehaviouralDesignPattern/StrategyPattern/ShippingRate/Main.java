package BehaviouralDesignPattern.StrategyPattern.ShippingRate;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {
        ShippingRateCalculator shippingRateCalculator = new ShippingRateCalculator();
        shippingRateCalculator.shippingRates.put(BigDecimal.ZERO, weight -> new BigDecimal("5.00"));
        shippingRateCalculator.shippingRates.put(new BigDecimal("10.00"), weight -> weight.multiply(new BigDecimal("10.00")));
        shippingRateCalculator.shippingRates.put(new BigDecimal("50.00"), weight -> new BigDecimal("20.00"));

        IO.println(shippingRateCalculator.getRateFor(new BigDecimal("5.00")));
        IO.println(shippingRateCalculator.getRateFor(new BigDecimal("25.00")));
    }
}
