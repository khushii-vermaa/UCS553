package food.utility;

import food.model.FoodOrder;

public class OrderUtility {

    public static boolean validateAmount(double amount) {
        return amount > 0;
    }
    public static boolean validateCustomerName(String name) {
        return name != null &&
               !name.trim().isEmpty() &&
               name.matches("[a-zA-Z ]+");
    }

    public static String generateOrderSummary(FoodOrder order) {

        return "Order ID: " + order.getOrderId()
                + "\nCustomer Name: " + order.getCustomerName()
                + "\nRestaurant: " + FoodOrder.getRestaurantName()
                + "\nOrder Amount: Rs. " + order.getAmount()
                + "\nDelivery Charge: Rs. " + order.calculateDeliveryCharge();
    }
}