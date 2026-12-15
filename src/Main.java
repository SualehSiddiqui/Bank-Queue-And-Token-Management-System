import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {

    static Scanner input = new Scanner(System.in);

    static TokenList tokenList = new TokenList();

    static BankQueue regularQueue = new BankQueue();
    static BankQueue priorityQueue = new BankQueue();

    static HistoryStack history = new HistoryStack();
    static CircularQueue servingBoard = new CircularQueue();

    static User[] users;

    static Token currentServing = null;
    static int tokenCounter = 1;

    public static void main(String[] args) {

        FileManager.initializeFiles();

        FileManager.loadTokens(tokenList, regularQueue, priorityQueue, servingBoard);

        users = FileManager.loadUsers();

        updateTokenCounter();

        System.out.println("==================================");
        System.out.println(" BANK QUEUE MANAGEMENT SYSTEM");
        System.out.println("==================================");

        while (true) {

            System.out.println("\n1. Login");
            System.out.println("2. Exit");

            int choice = readInt("Enter choice: ");

            if (choice == 1) {
                login();
            } else if (choice == 2) {
                FileManager.saveTokens(tokenList);
                System.out.println("System closed.");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    // Generate the next unique token ID
    static void updateTokenCounter() {

        for (int i = 0; i < tokenList.getSize(); i++) {

            String id = tokenList.getTokenAt(i).getTokenID();

            if (id.startsWith("T-")) {

                try {
                    int number = Integer.parseInt(id.substring(2));

                    if (number >= tokenCounter) {
                        tokenCounter = number + 1;
                    }
                } catch (NumberFormatException e) {
                    // Ignore IDs that do not follow the expected format
                }
            }
        }
    }

    // Read an integer safely
    static int readInt(String message) {

        while (true) {

            System.out.print(message);

            if (input.hasNextInt()) {
                int value = input.nextInt();
                input.nextLine();
                return value;
            }

            System.out.println("Please enter a valid number.");
            input.nextLine();
        }
    }

    // Login system
    static void login() {

        System.out.print("\nUsername: ");
        String username = input.nextLine();

        System.out.print("Password: ");
        String password = input.nextLine();

        User loggedIn = null;

        for (int i = 0; i < users.length; i++) {

            if (users[i].checkLogin(username, password)) {
                loggedIn = users[i];
                break;
            }
        }

        if (loggedIn == null) {
            System.out.println("Invalid username or password.");
            return;
        }

        System.out.println("\nLogin successful.");

        if (loggedIn.getRole().equalsIgnoreCase("Admin")) {
            adminMenu();
        } else {
            customerMenu(loggedIn);
        }
    }

    // ================= ADMIN PANEL =================

    static void adminMenu() {

        while (true) {

            System.out.println("\n========== ADMIN PANEL ==========");
            System.out.println("1. View Dashboard");
            System.out.println("2. View Waiting Queues");
            System.out.println("3. Call Next Token");
            System.out.println("4. Complete Current Service");
            System.out.println("5. Cancel Token");
            System.out.println("6. Undo Last Action");
            System.out.println("7. View Now Serving Board");
            System.out.println("8. Generate Reports");
            System.out.println("9. Logout");

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    Report.displayDashboard(tokenList);
                    break;

                case 2:
                    displayWaitingQueues();
                    break;

                case 3:
                    callNextToken();
                    break;

                case 4:
                    completeService();
                    break;

                case 5:
                    cancelToken(null);
                    break;

                case 6:
                    undoLastAction();
                    break;

                case 7:
                    servingBoard.displayBoard();
                    break;

                case 8:
                    reportMenu();
                    break;

                case 9:
                    System.out.println("Admin logged out.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Display both waiting queues
    static void displayWaitingQueues() {

        System.out.println("\n--- PRIORITY QUEUE ---");
        priorityQueue.displayQueue();

        System.out.println("\n--- REGULAR QUEUE ---");
        regularQueue.displayQueue();
    }

    // Call the next customer
    static void callNextToken() {

        if (currentServing != null) {
            System.out.println("Complete the current service first.");
            return;
        }

        Token token;

        if (!priorityQueue.isEmpty()) {
            token = priorityQueue.dequeue();
        } else if (!regularQueue.isEmpty()) {
            token = regularQueue.dequeue();
        } else {
            System.out.println("No customers are waiting.");
            return;
        }

        token.setStatus("Serving");
        currentServing = token;

        System.out.println("\nNow serving:");
        token.displayToken();
    }

    // Complete the current service
    static void completeService() {

        if (currentServing == null) {
            System.out.println("No customer is currently being served.");
            return;
        }

        Token token = currentServing;

        history.push(new HistoryStack.ActionRecord("SERVED", token, "Serving", token.getCategory(), 1));

        token.setStatus("Served");
        servingBoard.enqueue(token);

        currentServing = null;

        FileManager.saveTokens(tokenList);

        System.out.println("Service completed successfully.");
    }

    // Cancel a token
    // customerUsername is null when called by admin
    static void cancelToken(String customerUsername) {

        System.out.print("Enter Token ID: ");
        String tokenID = input.nextLine();

        Token token = tokenList.searchByID(tokenID);

        if (token == null) {
            System.out.println("Token not found.");
            return;
        }

        if (!token.getStatus().equalsIgnoreCase("Waiting")) {
            System.out.println("Only waiting tokens can be cancelled.");
            return;
        }

        if (customerUsername != null && !token.getCustomerName().equalsIgnoreCase(customerUsername)) {

            System.out.println("You can only cancel your own tokens.");
            return;
        }

        BankQueue selectedQueue;

        if (token.getCategory().equalsIgnoreCase("Priority")) {
            selectedQueue = priorityQueue;
        } else {
            selectedQueue = regularQueue;
        }

        int position = selectedQueue.removeByID(tokenID);

        if (position == -1) {
            System.out.println("Token could not be found in its queue.");
            return;
        }

        history.push(new HistoryStack.ActionRecord("CANCELLED", token, "Waiting", token.getCategory(), position));

        token.setStatus("Cancelled");

        FileManager.saveTokens(tokenList);

        System.out.println("Token cancelled successfully.");
    }

    // Undo the most recent serving or cancellation action
    static void undoLastAction() {

        HistoryStack.ActionRecord action = history.pop();

        if (action == null) {
            System.out.println("No action available to undo.");
            return;
        }

        Token token = action.getToken();

        if (action.getActionType().equalsIgnoreCase("CANCELLED")) {

            token.setStatus(action.getPreviousStatus());

            if (action.getQueueCategory().equalsIgnoreCase("Priority")) {
                priorityQueue.enqueueAtPosition(token, action.getQueuePosition());
            } else {
                regularQueue.enqueueAtPosition(token, action.getQueuePosition());
            }

            System.out.println("Cancellation undone.");

        } else if (action.getActionType().equalsIgnoreCase("SERVED")) {

            servingBoard.removeLatest();

            token.setStatus(action.getPreviousStatus());
            currentServing = token;

            System.out.println("Service completion undone.");
            System.out.println("Token is now serving again.");
        }

        FileManager.saveTokens(tokenList);
    }

    // Reports menu
    static void reportMenu() {

        System.out.println("\n========== REPORTS ==========");
        System.out.println("1. Sort by Token ID");
        System.out.println("2. Sort by Service Type");
        System.out.println("3. Back");

        int choice = readInt("Enter choice: ");

        switch (choice) {

            case 1:
                Report.sortByTokenID(tokenList);
                break;

            case 2:
                Report.sortByServiceType(tokenList);
                break;

            case 3:
                return;

            default:
                System.out.println("Invalid choice.");
        }
    }

    // ================= CUSTOMER PANEL =================

    static void customerMenu(User customer) {

        while (true) {

            System.out.println("\n========== CUSTOMER PANEL ==========");
            System.out.println("1. Generate New Token");
            System.out.println("2. View My Tokens");
            System.out.println("3. Check Queue Position");
            System.out.println("4. Cancel My Token");
            System.out.println("5. Logout");

            int choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    generateToken(customer);
                    break;

                case 2:
                    viewMyTokens(customer);
                    break;

                case 3:
                    checkQueuePosition(customer);
                    break;

                case 4:
                    cancelToken(customer.getUsername());
                    break;

                case 5:
                    System.out.println("Customer logged out.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // Generate a new customer token
    static void generateToken(User customer) {

        System.out.println("\nSelect Service:");
        System.out.println("1. Cash");
        System.out.println("2. Account Services");
        System.out.println("3. Loans");
        System.out.println("4. Customer Support");

        int choice = readInt("Enter service: ");

        String service;

        switch (choice) {

            case 1:
                service = "Cash";
                break;

            case 2:
                service = "Account Services";
                break;

            case 3:
                service = "Loans";
                break;

            case 4:
                service = "Customer Support";
                break;

            default:
                System.out.println("Invalid service.");
                return;
        }

        // Customers receive regular tokens by default.
        String category = "Regular";

        String tokenID = String.format("T-%04d", tokenCounter++);

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));

        Token token = new Token(tokenID, customer.getUsername(), service, category, "Waiting", timestamp);

        tokenList.addToken(token);
        regularQueue.enqueue(token);

        FileManager.saveTokens(tokenList);

        System.out.println("\nToken generated successfully!");
        token.displayToken();
    }

    // Display tokens belonging to the logged-in customer
    static void viewMyTokens(User customer) {

        boolean found = false;

        System.out.println("\n--- MY TOKENS ---");

        for (int i = 0; i < tokenList.getSize(); i++) {

            Token token = tokenList.getTokenAt(i);

            if (token.getCustomerName().equalsIgnoreCase(customer.getUsername())) {

                token.displayToken();
                System.out.println("-------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("You have not generated any tokens.");
        }
    }

    // Check a customer's queue position
    static void checkQueuePosition(User customer) {

        System.out.print("Enter your Token ID: ");
        String tokenID = input.nextLine();

        Token token = tokenList.searchByID(tokenID);

        if (token == null || !token.getCustomerName().equalsIgnoreCase(customer.getUsername())) {

            System.out.println("Token not found in your records.");
            return;
        }

        if (!token.getStatus().equalsIgnoreCase("Waiting")) {
            System.out.println("Token status: " + token.getStatus());
            return;
        }

        int position;

        if (token.getCategory().equalsIgnoreCase("Priority")) {
            position = priorityQueue.findPosition(tokenID);
        } else {
            position = regularQueue.findPosition(tokenID);
        }

        System.out.println("Your queue position: " + position);

        if (token.getCategory().equalsIgnoreCase("Regular")) {
            System.out.println("Priority queue waiting: " + priorityQueue.getSize());
            System.out.println("Total customers ahead (including priority): " + (priorityQueue.getSize() + position - 1));
        } else {
            System.out.println("Customers ahead in your queue: " + (position - 1));
        }
    }
}
