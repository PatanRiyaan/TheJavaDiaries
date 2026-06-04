package ChapterOne.CanteenSystemApp;

public class BeverageItem extends MenuItem {
    String bevItems[] = {"1. Coke 750ml", "2. Pepsi 750ml", "3. Sprite 750ml", "4. Fanta 750ml", "5. Coffee 250ml", "6. Indian Tea 250ml"};
    int bevPrices[] = {20, 25, 20, 25, 30, 15};
    @Override
    public void display() {
        System.out.println("-=-=-=-=-=-=-=-=-=-=-=-=-=-=-");
        System.out.println("Displaying Beverage items");
        for (int i = 0; i < bevItems.length; i++) {
            System.out.println(bevItems[i] + "\t\t - Rs." + bevPrices[i]);
        }
    }
}
