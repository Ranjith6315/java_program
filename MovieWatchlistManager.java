import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class MovieWatchlistManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> watchlist = new ArrayList<>();
        watchlist.add("Vikram");
        watchlist.add("Jailer");
        watchlist.add("Leo");
        watchlist.add("Master");

        System.out.println("Initial Watchlist: " + watchlist);


        System.out.print("Enter movie name to add: ");
        String newMovie = sc.nextLine().trim();
        int addPos = readInt(sc, "Enter position to insert (0 to " + watchlist.size() + "): ");

        if (addPos >= 0 && addPos <= watchlist.size()) {
            watchlist.add(addPos, newMovie);
            System.out.println("Updated Watchlist: " + watchlist);
        } else {
            System.out.println("Invalid position! Movie was not added. Valid range is 0 to " + watchlist.size() + ".");
        }

    
        System.out.print("Enter movie name to remove: ");
        String removeMovie = sc.nextLine().trim();
        if (watchlist.remove(removeMovie)) {
            System.out.println("Removed \"" + removeMovie + "\". Watchlist: " + watchlist);
        } else {
            System.out.println("\"" + removeMovie + "\" was not found in the watchlist.");
        }

        
        System.out.print("Enter movie name to search: ");
        String searchMovie = sc.nextLine().trim();
        if (watchlist.contains(searchMovie)) {
            System.out.println("\"" + searchMovie + "\" is in the watchlist.");
        } else {
            System.out.println("\"" + searchMovie + "\" is not in the watchlist.");
        }

        if (watchlist.isEmpty()) {
            System.out.println("Watchlist is empty; no index to display.");
        } else {
            int getIndex = readInt(sc, "Enter index to view movie (0 to " + (watchlist.size() - 1) + "): ");
            try {
                System.out.println("Movie at index " + getIndex + ": " + watchlist.get(getIndex));
            } catch (IndexOutOfBoundsException e) {
                System.out.println("Invalid index! Please enter a value between 0 and " + (watchlist.size() - 1) + ".");
            }
        }

        Collections.sort(watchlist);

        System.out.println("Sorted Final Watchlist: " + watchlist);
        System.out.println("Total number of movies: " + watchlist.size());

        sc.close();
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter an integer.");
            }
        }
    }
}
