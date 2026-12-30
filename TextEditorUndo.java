import java.util.Scanner;
import java.util.Stack;
import java.util.Vector;

public class TextEditorUndo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Vector<String> recordedActions = new Vector<>();
        System.out.print("How many text actions do you want to record? ");
        int count = 0;
        try {
            count = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid count; starting with 0 recorded actions.");
        }

        for (int i = 1; i <= count; i++) {
            System.out.print("Enter action " + i + ": ");
            recordedActions.add(sc.nextLine().trim());
        }

        Stack<String> undoStack = new Stack<>();
        for (String action : recordedActions) {
            undoStack.push(action);
        }

        System.out.println("Recorded Actions (Vector): " + recordedActions);

        if (!undoStack.empty()) {
            System.out.println("Most recent action (peek): " + undoStack.peek());
        } else {
            System.out.println("Stack is empty; nothing to peek.");
        }

        if (!undoStack.empty()) {
            String undone = undoStack.pop();
            System.out.println("Undone action (pop): " + undone);
        } else {
            System.out.println("Cannot undo: no actions left in the stack.");
        }

        System.out.print("Enter a new action to push onto the stack: ");
        String newAction = sc.nextLine().trim();
        undoStack.push(newAction);
        System.out.println("Pushed \"" + newAction + "\" onto the stack.");


        System.out.print("Enter an action to search in the stack: ");
        String searchAction = sc.nextLine().trim();
        int positionFromTop = undoStack.search(searchAction);
        if (positionFromTop != -1) {
            System.out.println("\"" + searchAction + "\" found at position " + positionFromTop + " from the top of the stack.");
        } else {
            System.out.println("\"" + searchAction + "\" was not found in the stack.");
        }

        System.out.println("Is stack empty? " + undoStack.empty());

        System.out.println("Final Stack: " + undoStack);
        System.out.println("Original Vector: " + recordedActions);

        sc.close();
    }
}