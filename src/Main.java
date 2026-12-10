
public class Main {

    public static void main(String[] args) {

        TokenList tokenList = new TokenList();

        // Create sample tokens
        Token t1 = new Token(
                "R-001", "Ahmed", "Cash", "Regular",
                "Waiting", "10-12-2026 10:30"
        );

        Token t2 = new Token(
                "P-002", "Ali", "Loans", "Priority",
                "Served", "10-12-2026 10:35"
        );

        Token t3 = new Token(
                "R-003", "Sara", "Account Services", "Regular",
                "Cancelled", "10-12-2026 10:40"
        );

        // Add tokens
        tokenList.addToken(t1);
        tokenList.addToken(t2);
        tokenList.addToken(t3);

        // Display all records
        System.out.println("\nALL TOKEN RECORDS:");
        tokenList.displayAllTokens();

        // Search for a token
        System.out.println("\nSEARCHING FOR R-003:");

        Token found = tokenList.searchByID("R-003");

        if (found != null) {
            found.displayToken();
        }
        else {
            System.out.println("Token not found.");
        }

        // Try deleting a token
        System.out.println("\nDELETING P-002:");
        tokenList.deleteToken("P-002");

        // Display updated list
        System.out.println("\nUPDATED TOKEN RECORDS:");
        tokenList.displayAllTokens();

        // Display total records
        System.out.println("Total tokens: " + tokenList.getSize());
    }
}
