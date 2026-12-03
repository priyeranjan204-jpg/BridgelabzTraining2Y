public class LibraryCatalog {
    public static BookNode removeDuplicates(BookNode head) {
        BookNode temp = head;

        while (temp != null && temp.next != null) {
            if (temp.data.bookId == temp.next.data.bookId) {
                temp.next = temp.next.next;
            } else {
                temp = temp.next;
            }
        }

        return head;
    }

    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }

        int count = 0;

        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }

        return count + searchByTitleRecursive(head.next, query);
    }

    public static void displayCatalog(BookNode head) {
        BookNode temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}
