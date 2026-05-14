package com.hastashilpa.artisan.util;

public final class PriceCalculator {
    public static final double DEFAULT_HOURLY_RATE = 120.0;
    public static final double OVERHEAD_RATE = 0.15;
    public static final double MARKUP = 2.5;

    private PriceCalculator() {
    }

    public static Result calculate(double costPerPole, double costPerStrip, double poles, double caneStrips, double hoursWorked) {
        double materialCost = (poles * costPerPole) + (caneStrips * costPerStrip);
        double laborCost = hoursWorked * DEFAULT_HOURLY_RATE;
        double subtotal = materialCost + laborCost;
        double overhead = subtotal * OVERHEAD_RATE;
        double totalCost = subtotal + overhead;
        double suggestedPrice = totalCost * MARKUP;
        double profitMargin = suggestedPrice == 0 ? 0 : ((suggestedPrice - totalCost) / suggestedPrice) * 100.0;
        double materialPercent = totalCost == 0 ? 0 : (materialCost / totalCost) * 100.0;
        return new Result(materialCost, laborCost, overhead, totalCost, suggestedPrice, profitMargin, materialPercent);
    }

    public static class Result {
        public final double materialCost;
        public final double laborCost;
        public final double overhead;
        public final double totalCost;
        public final double suggestedPrice;
        public final double profitMargin;
        public final double materialPercent;

        Result(double materialCost, double laborCost, double overhead, double totalCost, double suggestedPrice, double profitMargin, double materialPercent) {
            this.materialCost = materialCost;
            this.laborCost = laborCost;
            this.overhead = overhead;
            this.totalCost = totalCost;
            this.suggestedPrice = suggestedPrice;
            this.profitMargin = profitMargin;
            this.materialPercent = materialPercent;
        }
    }
}
