public class HistoryStack {
    private ActionRecord[] stack;
    private int top;

    public HistoryStack() {
        stack = new ActionRecord[10];
        top = -1;
    }

    private void resize() {
        ActionRecord[] newStack = new ActionRecord[stack.length * 2];

        for (int i = 0; i <= top; i++) {
            newStack[i] = stack[i];
        }

        stack = newStack;
    }

    public void push(ActionRecord record) {

        if (top == stack.length - 1) {
            resize();
        }

        top++;
        stack[top] = record;
    }

    public ActionRecord pop() {

        if (isEmpty()) {
            return null;
        }

        ActionRecord record = stack[top];

        stack[top] = null;
        top--;

        return record;
    }

    public ActionRecord peek() {

        if (isEmpty()) {
            return null;
        }

        return stack[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public int getSize() {
        return top + 1;
    }
}