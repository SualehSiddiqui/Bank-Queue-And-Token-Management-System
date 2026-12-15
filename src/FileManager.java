
import java.io.*;

public class FileManager {

    private static final String TOKEN_FILE = "data/tokens.csv";
    private static final String USER_FILE = "data/users.csv";

    // Create the data folder and default users file if needed
    public static void initializeFiles() {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        File userFile = new File(USER_FILE);

        if (!userFile.exists()) {

            try (PrintWriter writer = new PrintWriter(
                    new FileWriter(USER_FILE))) {

                writer.println("admin,admin123,Admin");
                writer.println("ahmed,12345,Customer");

            }
            catch (IOException e) {
                System.out.println("Could not create users file.");
            }
        }

        File tokenFile = new File(TOKEN_FILE);

        if (!tokenFile.exists()) {

            try {
                tokenFile.createNewFile();
            }
            catch (IOException e) {
                System.out.println("Could not create tokens file.");
            }
        }
    }

    // Load all tokens and rebuild the queues and serving board
    public static void loadTokens(
            TokenList tokenList,
            BankQueue regularQueue,
            BankQueue priorityQueue,
            CircularQueue servingBoard) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(TOKEN_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 6) {
                    System.out.println("Skipping invalid token record.");
                    continue;
                }

                Token token = new Token(
                        data[0],
                        data[1],
                        data[2],
                        data[3],
                        data[4],
                        data[5]
                );

                // Add token to the master list
                tokenList.addToken(token);

                // Rebuild waiting queues
                if (token.getStatus().equalsIgnoreCase("Waiting")) {

                    if (token.getCategory().equalsIgnoreCase("Priority")) {
                        priorityQueue.enqueue(token);
                    }
                    else {
                        regularQueue.enqueue(token);
                    }
                }

                // Rebuild the recently served board
                if (token.getStatus().equalsIgnoreCase("Served")) {
                    servingBoard.enqueue(token);
                }
            }

            System.out.println("Token records loaded successfully.");

        }
        catch (IOException e) {
            System.out.println("Error loading token records: " + e.getMessage());
        }
    }

    // Save all tokens to the CSV file
    public static void saveTokens(TokenList tokenList) {

        try (PrintWriter writer =
                     new PrintWriter(new FileWriter(TOKEN_FILE))) {

            for (int i = 0; i < tokenList.getSize(); i++) {

                Token token = tokenList.getTokenAt(i);

                writer.println(
                        token.getTokenID() + "," +
                                token.getCustomerName() + "," +
                                token.getServiceType() + "," +
                                token.getCategory() + "," +
                                token.getStatus() + "," +
                                token.getTimestamp()
                );
            }

        }
        catch (IOException e) {
            System.out.println("Error saving token records: " + e.getMessage());
        }
    }

    // Load user accounts from CSV
    public static User[] loadUsers() {

        User[] users = new User[10];
        int count = 0;

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(USER_FILE))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 3) {
                    continue;
                }

                if (count == users.length) {

                    User[] newUsers = new User[users.length * 2];

                    for (int i = 0; i < users.length; i++) {
                        newUsers[i] = users[i];
                    }

                    users = newUsers;
                }

                users[count] = new User(
                        data[0],
                        data[1],
                        data[2]
                );

                count++;
            }

        }
        catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }

        // Return an array containing only the loaded users
        User[] result = new User[count];

        for (int i = 0; i < count; i++) {
            result[i] = users[i];
        }

        return result;
    }
}