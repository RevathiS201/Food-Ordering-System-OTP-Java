package orders;
import java.util.Scanner;
public class OrderServiceImpl implements OrderService{
	private FoodMenu menu = new FoodMenu();

    @Override
    public void placeOrder(Customer customer) {

        Scanner sc = new Scanner(System.in);

        int generatedOTP = OTPGenerator.generateOTP();
        System.out.println("Generated OTP: " + generatedOTP);

        System.out.print("Enter OTP to verify: ");
        int userOTP = sc.nextInt();

        if (generatedOTP != userOTP) {
            System.out.println("Invalid OTP! Order cancelled.");
            return;
        }

        System.out.println("OTP Verified Successfully!");

        menu.displayMenu();

        System.out.print("Select food item: ");
        int choice = sc.nextInt();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        double total = menu.getPrice(choice) * quantity;

        System.out.println("\n----- BILL -----");
        System.out.println("Customer: " + customer.getName());
        System.out.println("Food: " + menu.getFoodName(choice));
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Amount: ₹" + total);
        System.out.println("Order Placed Successfully!");
    }
}
