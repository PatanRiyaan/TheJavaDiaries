package ChapterOne.CanteenSystemApp;

public class BeverageItem extends MenuItem {
    String bevItems[] = {"Coke 750ml", "Pepsi 750ml", "Sprite 750ml", "Fanta 750ml", "Coffee 250ml", "Indian Tea 250ml"};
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
