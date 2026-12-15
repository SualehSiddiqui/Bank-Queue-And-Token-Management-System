
public class HistoryStack {

    // Inner class to store action details
    public static class ActionRecord {

        private String actionType;
        private Token token;
        private String previousStatus;
        private String queueCategory;
        private int queuePosition;

        public ActionRecord(String actionType, Token token,
                            String previousStatus, String queueCategory,
                            int queuePosition) {

            this.actionType = actionType;
            this.token = token;
            this.previousStatus = previousStatus;
            this.queueCategory = queueCategory;
            this.queuePosition = queuePosition;
        }

        public String getActionType() {
            return actionType;
        }

        public Token getToken() {
            return token;
        }

        public String getPreviousStatus() {
            return previousStatus;
        }

        public String getQueueCategory() {
            return queueCategory;
        }

        public int getQueuePosition() {
            return queuePosition;
        }
    }

    // Stack implementation
    private ActionRecord[] stack;
    private int top;

    public HistoryStack() {
        stack = new ActionRecord[10];
        top = -1;
    }

    // Push action
    public void push(ActionRecord record) {

        if (top == stack.length - 1) {
            resize();
        }

        stack[++top] = record;
    }

    // Increase stack capacity
    private void resize() {

        ActionRecord[] newStack =
                new ActionRecord[stack.length * 2];

        for (int i = 0; i <= top; i++) {
            newStack[i] = stack[i];
        }

        stack = newStack;
    }

    // Pop latest action
    public ActionRecord pop() {

        if (isEmpty()) {
            return null;
        }

        ActionRecord record = stack[top];

        stack[top] = null;
        top--;

        return record;
    }

    // View latest action
    public ActionRecord peek() {

        if (isEmpty()) {
            return null;
        }

        return stack[top];
    }

    // Check empty
    public boolean isEmpty() {
        return top == -1;
    }

    // Get stack size
    public int getSize() {
        return top + 1;
    }
}
