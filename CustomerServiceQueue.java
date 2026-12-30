import java.util.LinkedList;
import java.util.Scanner;

public class CustomerServiceQueue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        LinkedList<String> queue = new LinkedList<>();
        queue.add("Arun");
        queue.add("Banu");
        queue.add("Charan");
        queue.add("Divya");

        System.out.println("Initial Queue: " + queue);

        // 1. Add a new customer at the beginning using addFirst()
        System.out.print("Enter VIP customer to add at the beginning: ");
        String firstCustomer = sc.nextLine().trim();
        queue.addFirst(firstCustomer);
        System.out.println("After addFirst(): " + queue);

        // 2. Add another customer at the end using addLast()
        System.out.print("Enter customer to add at the end: ");
        String lastCustomer = sc.nextLine().trim();
        queue.addLast(lastCustomer);
        System.out.println("After addLast(): " + queue);

        // 3. Display first and last customers using peekFirst() and peekLast()
        if (queue.isEmpty()) {
            System.out.println("Queue is empty; no first or last customer.");
        } else {
            System.out.println("First customer (peekFirst): " + queue.peekFirst());
            System.out.println("Last customer (peekLast): " + queue.peekLast());
        }

        // 4. Serve the next customer using poll()
        String served = queue.poll();
        if (served != null) {
            System.out.println("Served customer (poll): " + served);
        } else {
            System.out.println("Queue is empty; no customer to serve.");
        }
        System.out.println("After poll(): " + queue);

        // 5. Remove the last customer using removeLast()
        if (!queue.isEmpty()) {
            String removedLast = queue.removeLast();
            System.out.println("Removed last customer (removeLast): " + removedLast);
        } else {
            System.out.println("Queue is empty; cannot remove last customer.");
        }
        System.out.println("After removeLast(): " + queue);

        // 6. Search for a customer using contains()
        System.out.print("Enter customer name to search: ");
        String target = sc.nextLine().trim();
        if (queue.contains(target)) {
            System.out.println(target + " is currently in the queue.");
        } else {
            System.out.println(target + " is not in the queue.");
        }

        // 7. Display remaining customers and check if empty using isEmpty()
        System.out.println("Remaining Customers: " + queue);
        System.out.println("Is queue empty? " + queue.isEmpty());

        sc.close();
    }
}

