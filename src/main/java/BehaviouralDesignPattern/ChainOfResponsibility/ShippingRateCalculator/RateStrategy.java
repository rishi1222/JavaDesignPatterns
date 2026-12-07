package BehaviouralDesignPattern.ChainOfResponsibility.ShippingRateCalculator;

import java.math.BigDecimal;

@FunctionalInterface
public interface RateStrategy {
  BigDecimal calculate(BigDecimal shippingCost);

}
