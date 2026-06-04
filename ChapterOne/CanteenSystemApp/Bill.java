package ChapterOne.CanteenSystemApp;

public class Bill {
    public void generateBill(Order order) {
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("Generating Bill...");
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("The Pats Canteen");
        System.out.println("123 Main Street, Bangalore, India");
        System.out.println("Phone: +91 12345 67890");
        System.out.println("-------------------------------------");
        System.out.println("Food Items:");
        FoodItem foodItem = new FoodItem();
        for (int i = 0; i < order.qty.length; i++) {
            if (order.qty[i] > 0) {
                System.out.println(foodItem.foodItems[i] + " x " + order.qty[i] + " = Rs." + (foodItem.foodPrices[i] * order.qty[i]));
            }
        }
        System.out.println("Beverage Items:");
        BeverageItem beverageItem = new BeverageItem();
        for (int i = 0; i < order.bevQty.length; i++) {
            if (order.bevQty[i] > 0) {
                System.out.println(beverageItem.bevItems[i] + " x " + order.bevQty[i] + " = Rs." + (beverageItem.bevPrices[i] * order.bevQty[i]));
            }
        }
        System.out.println("Total Amount: Rs." + order.amt);
    }
}
