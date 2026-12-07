package BehaviouralDesignPattern.StrategyPattern.ShippingRate;

import java.math.BigDecimal;

@FunctionalInterface
public interface RateStrategy {
  BigDecimal calculate(BigDecimal shippingCost);

}
