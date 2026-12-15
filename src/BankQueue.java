
public class BankQueue {

    // Inner class for queue nodes
    private class QueueNode {
        Token token;
        QueueNode next;

        public QueueNode(Token token) {
            this.token = token;
            this.next = null;
        }
    }

    private QueueNode front;
    private QueueNode rear;
    private int size;

    public BankQueue() {
        front = null;
        rear = null;
        size = 0;
    }

    public void enqueue(Token token) {
        QueueNode newNode = new QueueNode(token);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    public Token dequeue() {
        if (front == null) {
            return null;
        }

        Token removedToken = front.token;

        front = front.next;

        if (front == null) {
            rear = null;
        }
        size--;

        return removedToken;
    }

    public int findPosition(String tokenID) {
        QueueNode current = front;
        int position = 1;

        while (current != null) {
            if (current.token.getTokenID().equalsIgnoreCase(tokenID)) {
                return position;
            }
            current = current.next;
            position++;
        }

        return -1;
    }

    // Insert a token at a specific position (1-based)
    public void enqueueAtPosition(Token token, int position) {

        QueueNode newNode = new QueueNode(token);

        if (front == null || position <= 1) {

            newNode.next = front;
            front = newNode;

            if (rear == null) {
                rear = newNode;
            }

            size++;
            return;
        }

        QueueNode current = front;
        int currentPosition = 1;

        while (current.next != null &&
                currentPosition < position - 1) {

            current = current.next;
            currentPosition++;
        }

        newNode.next = current.next;
        current.next = newNode;

        if (newNode.next == null) {
            rear = newNode;
        }

        size++;
    }

    // Remove a token by ID and return its original position
    public int removeByID(String tokenID) {

        QueueNode current = front;
        QueueNode previous = null;
        int position = 1;

        while (current != null) {

            if (current.token.getTokenID().equalsIgnoreCase(tokenID)) {

                if (previous == null) {
                    front = current.next;
                } else {
                    previous.next = current.next;
                }

                if (current == rear) {
                    rear = previous;
                }

                size--;
                return position;
            }

            previous = current;
            current = current.next;
            position++;
        }

        return -1;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public int getSize() {
        return size;
    }

    public void displayQueue() {
        if (front == null) {
            System.out.println("Queue is empty.");
            return;
        }
        QueueNode current = front;

        while (current != null) {
            current.token.displayToken();
            System.out.println("-------------------------");
            current = current.next;
        }
    }
}