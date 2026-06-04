package ChapterOne.CanteenSystemApp;
public class MenuItem {
    public void display(){
        FoodItem foodItem = new FoodItem();
        foodItem.display();
        BeverageItem beverageItem = new BeverageItem();
        beverageItem.display();        
    }
}
