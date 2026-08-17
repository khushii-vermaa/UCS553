package food.service;

import food.model.FoodOrder;
import food.model.Discountable;

public class OrderService {

    public static double calculateDiscount(FoodOrder order) {

        if (order instanceof Discountable) {
            Discountable discountable = (Discountable) order;
            return discountable.applyDiscount();
        }

        return 0;
    }
    public static double calculateFinalAmount(FoodOrder order) {

        double discount = calculateDiscount(order);
        double deliveryCharge = order.calculateDeliveryCharge();

        return order.getAmount() - discount + deliveryCharge;
    }
}