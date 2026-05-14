package com.hastashilpa.artisan;

import static org.junit.Assert.assertEquals;

import com.hastashilpa.artisan.util.PriceCalculator;

import org.junit.Test;

public class PriceCalculatorTest {
    @Test
    public void calculatesKnownPriceFormula() {
        PriceCalculator.Result result = PriceCalculator.calculate(180, 8, 3, 18, 5);

        assertEquals(684.0, result.materialCost, 0.001);
        assertEquals(600.0, result.laborCost, 0.001);
        assertEquals(192.6, result.overhead, 0.001);
        assertEquals(1476.6, result.totalCost, 0.001);
        assertEquals(3691.5, result.suggestedPrice, 0.001);
        assertEquals(60.0, result.profitMargin, 0.001);
    }
}
