public class LinkedList {
    Node head;

    public LinkedList() {
        this.head = null;
    }
    // 1. Siyahının əvvəlinə (başına) yeni düyün əlavə etmək
    public void insertAtHead(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
        System.out.println(data + " dəyəri siyahının əvvəlinə əlavə edildi.");
    }

    // 2. Siyahının sonuna yeni düyün əlavə etmək
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        System.out.println(data + " dəyəri siyahının sonuna əlavə edildi.");
    }

    // 3. Verilən dəyəri siyahıdan silmək
    public void deleteByKey(int key) {
        Node current = head;
        Node prev = null;


        if (current != null && current.data == key) {
            head = current.next;
            System.out.println(key + " dəyəri silindi.");
            return;
        }


        while (current != null && current.data != key) {
            prev = current;
            current = current.next;
        }


        if (current != null) {
            prev.next = current.next;
            System.out.println(key + " dəyəri silindi.");
        }
        else {
            System.out.println(key + " dəyəri siyahıda tapılmadı.");
        }
    }

    // 4. Siyahıdakı bütün elementləri çap etmək
    public void printList() {
        Node current = head;
        if (current == null) {
            System.out.println("Siyahı boşdur.");
            return;
        }

        System.out.print("Siyahı: ");
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("NULL");
    }


    public static void main(String[] args) {
        LinkedList list = new LinkedList();


        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtHead(5);
        list.insertAtEnd(30);

        list.printList();

        System.out.println("\nSilmə əməliyyatları:");
        list.deleteByKey(20);
        list.printList();

        list.deleteByKey(5);
        list.printList();

        list.deleteByKey(40);

        list.deleteByKey(30);
        list.printList();
    }
}