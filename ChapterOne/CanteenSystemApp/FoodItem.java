package ChapterOne.CanteenSystemApp;

public class FoodItem extends MenuItem {
    String foodItems[] = {"1. Veg Burger", "2. Chicken Burger", "3. French Fries", "4. Pizza", "5. Pasta", "6. Salad"};
    int foodPrices[] = {50, 60, 40, 100, 80, 70};
    @Override
    public void display() {
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("Displaying Food items");
        
        for (int i = 0; i < foodItems.length; i++) {
            System.out.println(foodItems[i] + "\t\t - Rs." + foodPrices[i]);
        }
    }
    
}
