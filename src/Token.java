public class Token {
    private String tokenID;
    private String customerName;
    private String serviceType;
    private String category;
    private String status;
    private String timestamp;

    public Token(String tokenID, String customerName, String serviceType, String category, String status, String timestamp) {
        this.tokenID = tokenID;
        this.customerName = customerName;
        this.serviceType = serviceType;
        this.category = category;
        this.status = status;
        this.timestamp = timestamp;
    }

    public String getTokenID() {
        return tokenID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayToken() {
        System.out.println("--------------------------------");
        System.out.println("Token ID      : " + tokenID);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Service       : " + serviceType);
        System.out.println("Category      : " + category);
        System.out.println("Status        : " + status);
        System.out.println("Timestamp     : " + timestamp);
        System.out.println("--------------------------------");
    }
}