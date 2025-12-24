import java.util.*;

public class MiniSearchEngine {

    // word -> list of document IDs
    private static HashMap<String, ArrayList<Integer>> index = new HashMap<>();

    // documentId -> document text
    private static HashMap<Integer, String> documents = new HashMap<>();

    private static Scanner sc = new Scanner(System.in);
    private static int docIdCounter = 1;

    public static void main(String[] args) {

        while (true) {
            printMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    addDocument();
                    break;
                case 2:
                    searchKeyword();
                    break;
                case 3:
                    viewIndex();
                    break;
                case 4:
                    viewDocuments();
                    break;
                case 5:
                    System.out.println("Exiting Search Engine.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ---------------- MENU ----------------

    private static void printMenu() {
        System.out.println("\n=== In-Memory Search Engine ===");
        System.out.println("1. Add Document");
        System.out.println("2. Search Keyword");
        System.out.println("3. View Index");
        System.out.println("4. View Documents");
        System.out.println("5. Exit");
        System.out.print("Enter choice: ");
    }

    private static int getChoice() {
        while (!sc.hasNextInt()) {
            sc.next();
            System.out.print("Enter valid number: ");
        }
        int choice = sc.nextInt();
        sc.nextLine();
        return choice;
    }

    // ---------------- CORE FEATURES ----------------

    private static void addDocument() {
        System.out.print("Enter document content: ");
        String content = sc.nextLine().trim().toLowerCase();

        if (content.isEmpty()) {
            System.out.println("Empty document ignored.");
            return;
        }

        int docId = docIdCounter++;
        documents.put(docId, content);

        String[] words = content.split("\\W+");

        for (String word : words) {
            if (word.isEmpty()) continue;

            index.putIfAbsent(word, new ArrayList<>());

            // Avoid duplicate docId for same word
            if (!index.get(word).contains(docId)) {
                index.get(word).add(docId);
            }
        }

        System.out.println("Document added with ID: " + docId);
    }

    private static void searchKeyword() {
        System.out.print("Enter keyword to search: ");
        String keyword = sc.nextLine().trim().toLowerCase();

        if (!index.containsKey(keyword)) {
            System.out.println("No documents found for keyword: " + keyword);
            return;
        }

        ArrayList<Integer> docIds = index.get(keyword);

        System.out.println("\nKeyword found in " + docIds.size() + " document(s):");

        for (int id : docIds) {
            System.out.println("Doc ID: " + id + " | Content: " + documents.get(id));
        }
    }

    private static void viewIndex() {
        if (index.isEmpty()) {
            System.out.println("Index is empty.");
            return;
        }

        System.out.println("\n--- Word Index ---");
        for (Map.Entry<String, ArrayList<Integer>> entry : index.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    private static void viewDocuments() {
        if (documents.isEmpty()) {
            System.out.println("No documents available.");
            return;
        }

        System.out.println("\n--- Documents ---");
        for (Map.Entry<Integer, String> entry : documents.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " | " + entry.getValue());
        }
    }
}
