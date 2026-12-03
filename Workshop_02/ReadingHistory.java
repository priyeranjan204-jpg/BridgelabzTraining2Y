public class ReadingHistory {
    HistoryNode head;
    HistoryNode tail;

    public void addHistory(Book book) {
        HistoryNode node = new HistoryNode(book);

        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            node.prev = tail;
            tail = node;
        }
    }

    public boolean removeHistory(int bookId) {
        HistoryNode temp = head;

        while (temp != null) {
            if (temp.data.bookId == bookId) {
                if (temp == head) {
                    head = temp.next;
                } else {
                    temp.prev.next = temp.next;
                }

                if (temp == tail) {
                    tail = temp.prev;
                } else {
                    temp.next.prev = temp.prev;
                }

                return true;
            }

            temp = temp.next;
        }

        return false;
    }

    public void displayForward() {
        HistoryNode temp = head;

        System.out.print("History (Forward): ");
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null) {
                System.out.print(" <-> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }

    public void displayBackward() {
        HistoryNode temp = tail;

        System.out.print("History (Backward): ");
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.prev != null) {
                System.out.print(" <-> ");
            }
            temp = temp.prev;
        }
        System.out.println();
    }
}
