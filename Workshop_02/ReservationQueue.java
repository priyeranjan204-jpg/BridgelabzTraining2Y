public class ReservationQueue {
    private static class Node {
        String name;
        Node next;

        Node(String name) {
            this.name = name;
        }
    }

    private Node front;
    private Node rear;

    public void joinWaitlist(String studentName) {
        Node node = new Node(studentName);

        if (rear == null) {
            front = node;
            rear = node;
        } else {
            rear.next = node;
            rear = node;
        }
    }

    public String allocateBook() {
        if (front == null) {
            return null;
        }

        String name = front.name;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return name;
    }

    public void displayWaitlist() {
        Node temp = front;

        System.out.print("Current Waitlist: ");
        while (temp != null) {
            System.out.print(temp.name);
            if (temp.next != null) {
                System.out.print(" -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }
}
