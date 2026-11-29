public class Main {
    public static void main(String[] args) {
        IOInterface io = IOInterface.getInstance();
        UserOperation users = UserOperation.getInstance();
        CustomerOperation customers = CustomerOperation.getInstance();

        while (true) {
            io.mainMenu();
            String choice = io.getUserInput("Enter your choice: ", 1)[0];

            switch (choice) {
                case "1" -> {
                    String[] input = io.getUserInput(
                            "Enter username, password, email, mobile: ", 4);

                    if (customers.registerCustomer(input[0], input[1], input[2], input[3])) {
                        io.printMessage("Registration successful!");
                    } else {
                        io.printErrorMessage("Registration", "Registration failed.");
                    }
                }

                case "2" -> {
                    String[] input = io.getUserInput(
                            "Enter username and password: ", 2);

                    try {
                        User user = users.login(input[0], input[1]);

                        if (user == null) {
                            io.printErrorMessage("Login", "Invalid username or password.");
                        } else {
                            io.printMessage("Login successful. Welcome, "
                                    + user.getUserName() + "!");

                            if (user instanceof Admin) {
                                runUserMenu(io, true);
                            } else if (user instanceof Customer) {
                                runUserMenu(io, false);
                            }
                        }
                    } catch (java.io.UncheckedIOException | org.json.JSONException e) {
                        io.printErrorMessage("Login", "Could not read the user data.");
                    }
                }

                case "3" -> {
                    io.printMessage("Goodbye!");
                    return;
                }

                default -> io.printErrorMessage("Main Menu", "Invalid choice.");
            }
        }
    }

    private static void runUserMenu(IOInterface io, boolean isAdmin) {
        String logoutChoice = isAdmin ? "8" : "6";

        while (true) {
            if (isAdmin) {
                io.mainMenu();
            } else {
                io.customerMenu();
            }

            String choice = io.getUserInput("Enter your choice: ", 1)[0];

            if (logoutChoice.equals(choice)) {
                return;
            }

            io.printMessage("This option is not connected yet.");
        }
    }
}