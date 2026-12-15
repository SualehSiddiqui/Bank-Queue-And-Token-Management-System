
public class Report {

    // Display dashboard statistics
    public static void displayDashboard(TokenList tokenList) {

        int total = 0;
        int waiting = 0;
        int serving = 0;
        int served = 0;
        int cancelled = 0;

        for (int i = 0; i < tokenList.getSize(); i++) {

            Token token = tokenList.getTokenAt(i);
            String status = token.getStatus();

            total++;

            if (status.equalsIgnoreCase("Waiting")) {
                waiting++;
            }
            else if (status.equalsIgnoreCase("Serving")) {
                serving++;
            }
            else if (status.equalsIgnoreCase("Served")) {
                served++;
            }
            else if (status.equalsIgnoreCase("Cancelled")) {
                cancelled++;
            }
        }

        System.out.println("\n========== DASHBOARD ==========");
        System.out.println("Total Tokens: " + total);
        System.out.println("Waiting: " + waiting);
        System.out.println("Serving: " + serving);
        System.out.println("Served: " + served);
        System.out.println("Cancelled: " + cancelled);
        System.out.println("================================");
    }

    // Display all tokens sorted by Token ID
    public static void sortByTokenID(TokenList tokenList) {

        Token[] tokens = getTokenArray(tokenList);

        if (tokens.length == 0) {
            System.out.println("No token records found.");
            return;
        }

        mergeSort(tokens, 0, tokens.length - 1, 1);

        System.out.println("\nTOKENS SORTED BY TOKEN ID:");

        for (Token token : tokens) {
            token.displayToken();
            System.out.println("-------------------------");
        }
    }

    // Display all tokens sorted by Service Type
    public static void sortByServiceType(TokenList tokenList) {

        Token[] tokens = getTokenArray(tokenList);

        if (tokens.length == 0) {
            System.out.println("No token records found.");
            return;
        }

        mergeSort(tokens, 0, tokens.length - 1, 2);

        System.out.println("\nTOKENS SORTED BY SERVICE TYPE:");

        for (Token token : tokens) {
            token.displayToken();
            System.out.println("-------------------------");
        }
    }

    // Copy tokens from linked list into an array
    private static Token[] getTokenArray(TokenList tokenList) {

        Token[] tokens = new Token[tokenList.getSize()];

        for (int i = 0; i < tokenList.getSize(); i++) {
            tokens[i] = tokenList.getTokenAt(i);
        }

        return tokens;
    }

    // Recursive Merge Sort
    // sortType 1 = Token ID
    // sortType 2 = Service Type
    private static void mergeSort(
            Token[] tokens, int left, int right, int sortType) {

        if (left < right) {

            int middle = left + (right - left) / 2;

            mergeSort(tokens, left, middle, sortType);
            mergeSort(tokens, middle + 1, right, sortType);

            merge(tokens, left, middle, right, sortType);
        }
    }

    // Merge two sorted portions
    private static void merge(
            Token[] tokens, int left, int middle,
            int right, int sortType) {

        int n1 = middle - left + 1;
        int n2 = right - middle;

        Token[] leftArray = new Token[n1];
        Token[] rightArray = new Token[n2];

        for (int i = 0; i < n1; i++) {
            leftArray[i] = tokens[left + i];
        }

        for (int j = 0; j < n2; j++) {
            rightArray[j] = tokens[middle + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = left;

        while (i < n1 && j < n2) {

            String first;
            String second;

            if (sortType == 1) {
                first = leftArray[i].getTokenID();
                second = rightArray[j].getTokenID();
            }
            else {
                first = leftArray[i].getServiceType();
                second = rightArray[j].getServiceType();
            }

            if (first.compareToIgnoreCase(second) <= 0) {
                tokens[k] = leftArray[i];
                i++;
            }
            else {
                tokens[k] = rightArray[j];
                j++;
            }

            k++;
        }

        while (i < n1) {
            tokens[k] = leftArray[i];
            i++;
            k++;
        }

        while (j < n2) {
            tokens[k] = rightArray[j];
            j++;
            k++;
        }
    }
}
