package food.main;

import food.model.FoodOrder;
import food.model.RegularOrder;
import food.model.PremiumOrder;
import food.utility.OrderUtility;
import food.service.OrderService;

public class Main {

    public static void main(String[] args) {

        // Set restaurant name
        FoodOrder.setRestaurantName("Food Paradise");

        // Creating six orders
        FoodOrder[] orders = new FoodOrder[6];

        orders[0] = new RegularOrder(101, "Khushi", 500);
        orders[1] = new PremiumOrder(102, "Rahul", 1000);
        orders[2] = new RegularOrder(103, "Ananya", 750);
        orders[3] = new PremiumOrder(104, "Rohan", 1200);
        orders[4] = new RegularOrder(105, "Priya", 600);
        orders[5] = new PremiumOrder(106, "Aman", 1500);

        System.out.println("==============================================");
        System.out.println("           ONLINE FOOD DELIVERY");
        System.out.println("==============================================");

        // Display bills
        for (FoodOrder order : orders) {

            System.out.println("\n----------------------------------------------");

            // Validation
            if (!OrderUtility.validateAmount(order.getAmount())) {
                System.out.println("Invalid Amount!");
                continue;
            }

            if (!OrderUtility.validateCustomerName(order.getCustomerName())) {
                System.out.println("Invalid Customer Name!");
                continue;
            }

            // Basic order information
            System.out.println("Order ID       : " + order.getOrderId());
            System.out.println("Customer Name  : " + order.getCustomerName());
            System.out.println("Order Type     : "
                    + order.getClass().getSimpleName());

            // Bill
            double bill = order.getAmount();

            // Discount
            double discount = OrderService.calculateDiscount(order);

            // Delivery charge
            double deliveryCharge = order.calculateDeliveryCharge();

            // Final amount
            double finalAmount =
                    OrderService.calculateFinalAmount(order);

            System.out.println("Bill Amount    : Rs. " + bill);
            System.out.println("Discount       : Rs. " + discount);
            System.out.println("Delivery Charge: Rs. " + deliveryCharge);
            System.out.println("Final Payable  : Rs. " + finalAmount);
        }

        System.out.println("\n==============================================");

        // Display total number of orders
        FoodOrder.displayTotalOrders();

        System.out.println("==============================================");
    }
}
