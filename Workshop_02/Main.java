public class Main {
    public static void main(String[] args) {
        Book b1 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b2 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b3 = new Book(102, "Java Basics", "James", 300.0);
        Book b4 = new Book(103, "Python Guide", "Guido", 600.0);
        Book b5 = new Book(104, "Database Systems", "Raghu", 500.0);
        Book b6 = new Book(105, "Computer Networks", "Andrew", 700.0);

        BookNode head = new BookNode(b1);
        head.next = new BookNode(b2);
        head.next.next = new BookNode(b3);
        head.next.next.next = new BookNode(b4);
        head.next.next.next.next = new BookNode(b5);
        head.next.next.next.next.next = new BookNode(b6);

        System.out.println("Unique Catalog:");
        head = LibraryCatalog.removeDuplicates(head);
        LibraryCatalog.displayCatalog(head);

        System.out.println();
        System.out.println("Recursive Search Results for 'data':");
        int count = LibraryCatalog.searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + count);

        System.out.println();
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b1);
        history.addHistory(b3);
        history.addHistory(b5);
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();

        System.out.println();
        ReturnStack stack = new ReturnStack();
        stack.returnBook(b1);
        stack.returnBook(b4);
        stack.returnBook(b6);
        System.out.println("Top of Drop-Box: " + stack.peekTopReturn());
        System.out.println("Processed Return: " + stack.processReturn());
        System.out.println("Next Top of Drop-Box: " + stack.peekTopReturn());

        System.out.println();
        ReservationQueue queue = new ReservationQueue();
        queue.joinWaitlist("Aarav");
        queue.joinWaitlist("Priya");
        queue.joinWaitlist("Rohan");
        System.out.println("Allocated book to: " + queue.allocateBook());
        queue.displayWaitlist();
    }
}
