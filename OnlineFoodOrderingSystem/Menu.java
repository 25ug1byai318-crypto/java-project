import java.util.ArrayList;
import java.util.List;

public class Menu {
    private List<FoodItem> items = new ArrayList<>();

    public void addItem(FoodItem item) {
        items.add(item);
    }

    public FoodItem getItem(int id) {
        for (FoodItem item : items) {
            if (item.getId() == id) return item;
        }
        return null;
    }

    public void displayMenu() {
        System.out.println("\n------ MENU ------");
        for (FoodItem item : items) {
            item.displayDetails();
        }
    }
}
