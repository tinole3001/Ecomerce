import java.util.Scanner;
import java.util.List;
import org.json.JSONObject;

class IOInterface {
    public void printErrorMessage(String errorSource, String errorMessage) {
        System.out.println("[Error - " + errorSource + "] " + errorMessage);
    }
    private final Scanner scanner = new Scanner(System.in);
    private static final IOInterface INSTANCE = new IOInterface();

    private IOInterface() {
    }

    public static IOInterface getInstance() {
        return INSTANCE;
    }
    public String[] getUserInput(String message, int numOfArgs) {
        System.out.print(message);
        String input = scanner.nextLine();
        String[] args = input.split(" ", numOfArgs);
        if (args.length != numOfArgs) {
            System.out.println("Invalid number of arguments. Please try again.");
            return getUserInput(message, numOfArgs);
        }
        return args;
    }
    public void mainMenu() {
        System.out.println("Welcome to the User Management System!");
        System.out.println("Please select an option:");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Exit");
    }
    public void customerMenu() {
        System.out.println("Welcome to the Customer Menu!");
        System.out.println("Please select an option:");
        System.out.println("1. Show Profile");
        System.out.println("2. Update Profile");
        System.out.println("3. Show products");
        System.out.println("4. Show history order");
        System.out.println("5. Generate all consumption figures");
        System.out.println("6. Logout");
    }
    public void showList (String userRole, String listType, List<?> objectList, int pageNumber, int totalPages) {
        System.out.println("Page " + pageNumber + " of " + totalPages);
        System.out.println("List of " + listType + ":");
        for (Object obj : objectList) {
            if (userRole.equals("customer") && obj instanceof Customer) {
                Customer customer = (Customer) obj;
                System.out.println(customer.toString());
            } else if (userRole.equals("admin") && obj instanceof User) {
                User user = (User) obj;
                System.out.println(user.toString());
            }
        }
    }
    public void printMessage(String message) {
        System.out.println(message);
    }
    public void printObject(JSONObject jsonObject) {
        System.out.println(jsonObject.toString());
    }
}