
public class CircularQueue {

    private Token[] queue;
    private int front;
    private int rear;
    private int size;

    private final int CAPACITY = 5;

    // Constructor
    public CircularQueue() {
        queue = new Token[CAPACITY];
        front = 0;
        rear = -1;
        size = 0;
    }

    // Add a recently served token
    public void enqueue(Token token) {

        if (size < CAPACITY) {

            rear = (rear + 1) % CAPACITY;
            queue[rear] = token;
            size++;

        }
        else {

            // Replace the oldest token
            front = (front + 1) % CAPACITY;

            rear = (rear + 1) % CAPACITY;
            queue[rear] = token;
        }
    }

    // Display the recently served tokens
    public void displayBoard() {

        if (size == 0) {
            System.out.println("No customers have been served yet.");
            return;
        }

        System.out.println("\n========== NOW SERVING BOARD ==========");

        for (int i = 0; i < size; i++) {

            int index = (front + i) % CAPACITY;

            Token token = queue[index];

            System.out.println(
                    token.getTokenID() + " | " +
                            token.getCustomerName() + " | " +
                            token.getServiceType()
            );
        }

        System.out.println("=======================================");
    }


    // Remove the most recently added token
    public Token removeLatest() {

        if (size == 0) {
            return null;
        }

        Token removed = queue[rear];
        queue[rear] = null;

        if (size == 1) {
            front = 0;
            rear = -1;
            size = 0;
        }
        else {
            rear = (rear - 1 + CAPACITY) % CAPACITY;
            size--;
        }

        return removed;
    }


    // Return number of stored tokens
    public int getSize() {
        return size;
    }

    // Check whether the board is empty
    public boolean isEmpty() {
        return size == 0;
    }
}