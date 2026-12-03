public class ReturnStack {
    private static class Node {
        Book data;
        Node next;

        Node(Book data) {
            this.data = data;
        }
    }

    private Node top;

    public void returnBook(Book book) {
        Node node = new Node(book);
        node.next = top;
        top = node;
    }

    public Book processReturn() {
        if (top == null) {
            System.out.println("Drop-box is empty");
            return null;
        }

        Book book = top.data;
        top = top.next;
        return book;
    }

    public Book peekTopReturn() {
        if (top == null) {
            return null;
        }

        return top.data;
    }
}
