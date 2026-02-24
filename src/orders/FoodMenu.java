package orders;
import java.util.HashMap;
import java.util.Map;
public class FoodMenu {
	private Map<Integer, String> menu = new HashMap<>();
    private Map<Integer, Double> price = new HashMap<>();

    public FoodMenu() {
        menu.put(1, "Burger");
        menu.put(2, "Pizza");
        menu.put(3, "Pasta");
        menu.put(4, "Sandwich");

        price.put(1, 120.0);
        price.put(2, 250.0);
        price.put(3, 180.0);
        price.put(4, 100.0);
    }

    public void displayMenu() {
        System.out.println("\n---- Food Menu ----");
        for (int key : menu.keySet()) {
            System.out.println(key + ". " + menu.get(key) + " - ₹" + price.get(key));
        }
    }

    public double getPrice(int choice) {
        return price.getOrDefault(choice, 0.0);
    }

    public String getFoodName(int choice) {
        return menu.getOrDefault(choice, "Invalid");
    }

}
