import java.util.InputMismatchException;
import java.util.Scanner;

class BooksNotAvailableException extends Exception {
    public BooksNotAvailableException(String message) {
        super(message);
    }
}

public class LibraryBookBorrowingSystem {
    public static void main(String[] args) {
        int availableBooks = 30;
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter the number of books required: ");
            int requestedBooks = scanner.nextInt();

            if (requestedBooks <= 0) {
                throw new IllegalArgumentException("Requested quantity must be greater than zero.");
            }

            if (requestedBooks > availableBooks) {
                throw new BooksNotAvailableException(
                    "Only " + availableBooks + " books are available."
                );
            }

            availableBooks -= requestedBooks;
            System.out.println("Books borrowed successfully!");
            System.out.println("Remaining available books: " + availableBooks);
        } catch (BooksNotAvailableException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter a whole number.");
        } finally {
            scanner.close();
        }
    }
}
