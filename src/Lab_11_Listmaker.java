import java.util.ArrayList;
import java.util.Scanner;

public class Lab_11_Listmaker {

    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        final String MENU_PROMPT = "Select an option: A (Add), D (Delete), I (Insert), P (Print), Q (Quit)";
        final String MENU_REGEX = "[AaDdIiPpQq]";
        boolean running = true;

        do {
            displayList();

            String command = SafeInput.getRegExString(in, MENU_PROMPT, MENU_REGEX);
            command = command.toUpperCase();

            switch (command) {
                case "A":
                    addToList();
                    break;
                case "D":
                    deleteFromList();
                    break;
                case "I":
                    insertToList();
                    break;
                case "P":
                    displayList();
                    break;
                case "Q":
                    running = !quitProgram();
                    break;
            }

        } while (running);
    }

    /**
     * Displays the current list with 1-based numbering.
     */
    private static void displayList() {
        System.out.println("\n-------------------------------------------");
        if (list.isEmpty()) {
            System.out.println("The list is currently empty.");
        } else {
            for (int i = 0; i < list.size(); i++) {

                System.out.printf("%d: %s\n", (i + 1), list.get(i));
            }
        }
        System.out.println("-------------------------------------------");
    }

    /**
     * Adds an item to the end of the list.
     */
    private static void addToList() {
        String item = SafeInput.getNonZeroLenString(in, "Enter the item to add");
        list.add(item);
    }

    /**
     * Deletes an item from the list based on user-selected number.
     */
    private static void deleteFromList() {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }


        int low = 1;
        int high = list.size();
        int itemNum = SafeInput.getRangedInt(in, "Enter the number of the item to delete", low, high);


        list.remove(itemNum - 1);
    }

    /**
     * Inserts an item at a user-selected location.
     */
    private static void insertToList() {
        String item = SafeInput.getNonZeroLenString(in, "Enter the item to insert");


        int low = 1;
        int high = list.size() + 1;

        int position = SafeInput.getRangedInt(in, "Enter the position to insert", low, high);


        list.add(position - 1, item);
    }

    /**
     * Prompts the user to confirm quit.
     * @return true if the user wants to quit, false otherwise.
     */
    private static boolean quitProgram() {
        return SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
    }
}