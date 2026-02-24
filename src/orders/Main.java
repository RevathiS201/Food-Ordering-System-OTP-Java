package orders;
import java.util.Scanner;
public class Main {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(" Welcome to Food Ordering System =====");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your phone number: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(name, phone);

        OrderService service = new OrderServiceImpl();
        service.placeOrder(customer);
    }

}
