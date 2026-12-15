public class TokenList {
    private class TokenNode {
        Token token;
        TokenNode next;

        // Constructor
        public TokenNode(Token token) {
            this.token = token;
            this.next = null;
        }
    }

    private TokenNode head;
    private TokenNode tail;
    private int size;

    public TokenList() {
        head = null;
        tail = null;
        size = 0;
    }

    public void addToken(Token token) {

        TokenNode newNode = new TokenNode(token);

        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
        System.out.println("Token added successfully.");
    }

    public Token searchByID(String tokenID) {

        TokenNode current = head;

        while (current != null) {

            if (current.token.getTokenID().equalsIgnoreCase(tokenID)) {
                return current.token;
            }

            current = current.next;
        }

        return null;
    }

    public boolean deleteToken(String tokenID) {

        if (head == null) {
            return false;
        }

        TokenNode current = head;
        TokenNode previous = null;

        while (current != null) {

            if (current.token.getTokenID().equalsIgnoreCase(tokenID)) {

                String status = current.token.getStatus();

                if (status.equalsIgnoreCase("Waiting") ||
                        status.equalsIgnoreCase("Serving")) {

                    System.out.println("Cannot delete a waiting or serving token.");
                    return false;
                }

                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }

                // If the last node is being deleted
                if (current == tail) {
                    tail = previous;
                }

                size--;
                System.out.println("Token deleted successfully.");
                return true;
            }

            previous = current;
            current = current.next;
        }

        System.out.println("Token not found.");
        return false;
    }


    // Get a token using its index
    public Token getTokenAt(int index) {

        if (index < 0 || index >= size) {
            return null;
        }

        TokenNode current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.token;
    }


    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public TokenNode getHead() {
        return head;
    }

    public void displayAllTokens() {
        if (head == null) {
            System.out.println("No token records found.");
            return;
        }

        TokenNode current = head;

        while (current != null) {
            current.token.displayToken();
            System.out.println("-------------------------");

            current = current.next;
        }
    }
}
