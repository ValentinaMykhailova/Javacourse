package org.example;


public class Main {

    static void main() {

        double pricePerUnit = 25.50; // цена одной единицы товара
        double weightPerUnit = 0.8;  // вес одной единицы в килограммах
        int quantity = 4;            // количество единиц
        boolean hasDiscount = true;   // есть ли льгота на пошлину

        double priceUnits = calculatePriceUnits(pricePerUnit, quantity);
        double weightOrder = calculateWeightOrder(weightPerUnit, quantity);
        double deliveryOrderPrice = calculateDeliveryOrderPrice(weightOrder);
        int percentDiscount = calculatePercentDiscount(hasDiscount, priceUnits);
        double priceDiscount = calculateDiscountPrice(percentDiscount, priceUnits);
        double priceUnitsWithDiscount = calculatePriceUnitsWithDiscount(priceUnits, priceDiscount);
        int percentDuty = calculatePercentDuty(priceUnitsWithDiscount, hasDiscount);
        double priceDuty = calculateDutyPrice(percentDuty, priceUnitsWithDiscount);
        double totalOrderPrice = calculateTotalOrderPrice(priceUnitsWithDiscount, deliveryOrderPrice, priceDuty);

        //Units
        System.out.println("Price Units: " + priceUnits);
        System.out.println("Price Discount: " + priceDiscount);
        System.out.println("Price Units With Discount: " + priceUnitsWithDiscount);

        //Delivery
        System.out.println("Weight Order: " + weightOrder);
        System.out.println("Delivery Order Price: " + deliveryOrderPrice);

        //Duty
        System.out.println("Price Duty: " + priceDuty);

        //Total Order Price
        System.out.println("Total Order Price: " + totalOrderPrice);
    }

    public static double calculatePriceUnits(double pricePerUnit, int quantity) {
        return pricePerUnit * quantity;
    }

    public static double calculateWeightOrder(double weightPerUnit, int quantity) {
        return weightPerUnit * quantity;
    }

    public static double calculateDeliveryOrderPrice(double weightOrder) {
        if (weightOrder < 2) {
            return 5;
        }
        return 12;
    }

    public static int calculatePercentDiscount(boolean hasDiscount, double priceUnits) {
        if (hasDiscount && priceUnits > 50) {
            return 10;
        }
        return 0;
    }

    public static double calculateDiscountPrice(int percentDiscount, double priceUnits) {
        return priceUnits / 100 * percentDiscount;
    }

    public static double calculatePriceUnitsWithDiscount(double priceUnits, double priceDiscount) {
        return priceUnits - priceDiscount;
    }

    public static int calculatePercentDuty(double priceUnitsWithDiscount, boolean hasDiscount) {
        if (priceUnitsWithDiscount > 100 && !hasDiscount) {
            return 10;
        }
        return 0;
    }

    public static double calculateDutyPrice(int percentDuty, double priceUnitsWithDiscount) {
        return priceUnitsWithDiscount / 100 * percentDuty;
    }

    public static double calculateTotalOrderPrice(double priceUnitsWithDiscount, double deliveryOrderPrice, double priceDuty){
        return priceUnitsWithDiscount + deliveryOrderPrice + priceDuty;
    }
}
