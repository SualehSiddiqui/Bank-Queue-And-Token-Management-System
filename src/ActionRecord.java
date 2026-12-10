public class ActionRecord {
    private String actionType;
    private Token token;
    private String previousStatus;
    private String queueCategory;
    private int queuePosition;

    public ActionRecord(String actionType, Token token, String previousStatus, String queueCategory, int queuePosition) {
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