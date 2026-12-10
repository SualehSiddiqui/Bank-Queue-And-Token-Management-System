public class TokenList {
    private class Node {
        Token token;
        Node next;

        // Constructor
        public Node(Token token) {
            this.token = token;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size;

    public TokenList() {
        head = null;
        tail = null;
        size = 0;
    }

    public void addToken(Token token) {

        Node newNode = new Node(token);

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

        Node current = head;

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

        Node current = head;
        Node previous = null;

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

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public Node getHead() {
        return head;
    }

    public void displayAllTokens() {
        if (head == null) {
            System.out.println("No token records found.");
            return;
        }

        Node current = head;

        while (current != null) {
            current.token.displayToken();
            System.out.println("-------------------------");

            current = current.next;
        }
    }
}
