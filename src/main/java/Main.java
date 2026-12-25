
public class Main {

    public static void main(String[] args) {

        LibraryService library = new LibraryService();
        FineCalculator calculator = new FineCalculator();

        System.out.println("=== Library Management System ===");

        // Add a book
        int copies = library.addBook("Java Programming", 3);
        System.out.println("Book added successfully.");
        System.out.println("Available copies: " + copies);

        // Issue a book
        try {
            copies = library.issueBook("Java Programming");
            System.out.println("Book issued successfully.");
            System.out.println("Remaining copies: " + copies);
        } catch (BookUnavailableException e) {
            System.out.println(e.getMessage());
        }

        // Return a book
        copies = library.returnBook("Java Programming");
        System.out.println("Book returned successfully.");
        System.out.println("Available copies: " + copies);

        // Calculate overdue fine
        double fine = calculator.calculateFine(10);
        System.out.println("Overdue notification: Book is overdue.");
        System.out.println("Fine amount: Rs. " + fine);
    }
}
