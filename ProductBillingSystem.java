
import java.util.InputMismatchException;
import java.util.Scanner;

public class ProductBillingSystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter product price: ");
            double price = scanner.nextDouble();

            if (price <= 0) {
                throw new IllegalArgumentException("Product price must be greater than zero.");
            }

            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();

            if (quantity < 0) {
                throw new IllegalArgumentException("Quantity cannot be negative.");
            } else if (quantity == 0) {
                System.out.println("Please select at least one product!");
            } else {
                double totalAmount = price * quantity;
                System.out.printf("Total amount: %.2f%n", totalAmount);
            }
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter numeric values only.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}