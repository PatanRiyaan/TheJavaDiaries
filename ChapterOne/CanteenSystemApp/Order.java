package ChapterOne.CanteenSystemApp;
import java.util.Scanner;
public class Order extends MenuItem {
    double amt = 0.0d;
    int qty[] = new int[6];
    int bevQty[] = new int[6];
    static Scanner sc = new Scanner(System.in);


    public void getorder(){
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        
        //Food order

        System.out.println("Enter your choice of menu item to order:");
        FoodItem foodItem = new FoodItem();
        foodItem.display();

        boolean ordering = true;
        while (ordering) {
        System.out.println("Enter '0' to view beverage items. This means you do not wish to order any more food item.");
        System.out.println("Please enter the number of the menu item you would like to order:");
        int choice = sc.nextInt();
        switch (choice) {
            case 0:
                ordering = false;
                break;
            case 1:
                System.out.println("You have ordered a Veg Burger.");
                amt += foodItem.foodPrices[0];
                qty[0]++;
                break;
            case 2:
                System.out.println("You have ordered a Chicken Burger.");
                amt += foodItem.foodPrices[1];
                qty[1]++;
                break;
            case 3:
                System.out.println("You have ordered French Fries.");
                amt += foodItem.foodPrices[2];
                qty[2]++;
                break;
            case 4:
                System.out.println("You have ordered a Pizza.");
                amt += foodItem.foodPrices[3];
                qty[3]++;
                break;
            case 5:
                System.out.println("You have ordered Pasta.");
                amt += foodItem.foodPrices[4];
                qty[4]++;
                break;
            case 6:
                System.out.println("You have ordered a Salad.");
                amt += foodItem.foodPrices[5];
                qty[5]++;
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
            }
        }

        //Beverage order
        ordering = true;
        BeverageItem beverageItem = new BeverageItem();
        beverageItem.display();
        while (ordering) {
        System.out.println("Enter '0' to finish your order. This means you do not wish to order any beverage item.");
        System.out.println("Please enter the number of the beverage item you would like to order:");
        int bevChoice = sc.nextInt();
        switch (bevChoice) {
            case 0:
                ordering = false;
                break;
            case 1:
                System.out.println("You have ordered a Coke 750ml.");
                amt += beverageItem.bevPrices[0];
                bevQty[0]++;
                break;
            case 2:
                System.out.println("You have ordered a Pepsi 750ml.");
                amt += beverageItem.bevPrices[1];
                bevQty[1]++;
                break;
            case 3:
                System.out.println("You have ordered a Sprite 750ml.");
                amt += beverageItem.bevPrices[2];
                bevQty[2]++;
                break;
            case 4:
                System.out.println("You have ordered a Fanta 750ml.");
                amt += beverageItem.bevPrices[3];
                bevQty[3]++;
                break;
            case 5:
                System.out.println("You have ordered a Coffee 250ml.");
                amt += beverageItem.bevPrices[4];
                bevQty[4]++;
                break;
            case 6:
                System.out.println("You have ordered an Indian Tea 250ml.");
                amt += beverageItem.bevPrices[5];
                bevQty[5]++;
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                break;
            }
        }
    }

    public void displayBill(){
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("Here is your bill:");
        FoodItem foodItem = new FoodItem();
        BeverageItem beverageItem = new BeverageItem();
        for (int i = 0; i < qty.length; i++) {
            if (qty[i] > 0) {
                System.out.println(foodItem.foodItems[i] + " x " + qty[i] + "\t\t - Rs." + (foodItem.foodPrices[i] * qty[i]));
            }
        }
        for (int i = 0; i < bevQty.length; i++) {
            if (bevQty[i] > 0) {
                System.out.println(beverageItem.bevItems[i] + " x " + bevQty[i] + "\t\t - Rs." + (beverageItem.bevPrices[i] * bevQty[i]));
            }
        }
        System.out.println("Total Amount: Rs." + amt);
    }

    public void applyCoupon(String couponCode) {
        double discount = 0.0d;
        switch (couponCode) {
            case "DISCOUNT10":
                discount = 0.1 * amt;
                break;
            case "DISCOUNT20":
                discount = 0.2 * amt;
                break;
            case "DISCOUNT30":
                discount = 0.3 * amt;
                break;
            default:
                System.out.println("Invalid coupon code. No discount will be applied.");
                return;
        }
        amt -= discount;
        System.out.println("Coupon applied successfully! You got a discount of Rs." + discount);
        System.out.println("Your new total amount is: Rs." + amt);
    }
    
}
