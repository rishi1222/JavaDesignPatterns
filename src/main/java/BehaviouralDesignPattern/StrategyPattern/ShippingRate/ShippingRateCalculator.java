package BehaviouralDesignPattern.StrategyPattern.ShippingRate;

import java.math.BigDecimal;
import java.util.NavigableMap;
import java.util.TreeMap;

public class ShippingRateCalculator {
     public final NavigableMap<BigDecimal, RateStrategy> shippingRates = new TreeMap<>();

     public void addShippingRates(BigDecimal lowerBound, RateStrategy strategy){
          shippingRates.put(lowerBound, strategy);
     }

     public BigDecimal getRateFor(BigDecimal input){
          var entry = shippingRates.floorEntry(input);
          if (entry==null){
               throw new IllegalArgumentException("Input is below the lowest class boundary");
          }

          return entry.getValue().calculate(input);
     }

}
