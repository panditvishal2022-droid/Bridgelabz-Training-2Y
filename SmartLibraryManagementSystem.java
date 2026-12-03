public public class SmartLibraryManagementSystem {

    // ==================== DATA MODELS ====================
    static class Book {
        int bookId;
        String title;
        String author;
        double price;

        public Book(int bookId, String title, String author, double price) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.price = price;
        }

        @Override
        public String toString() {
            return "[" + bookId + "] " + title + " (Rs. " + price + ")";
        }
    }

    // Node for Singly Linked List (Tasks 1 & 2)
    static class BookNode {
        Book data;
        BookNode next;

        public BookNode(Book data) {
            this.data = data;
            this.next = null;
        }
    }

    // Node for Doubly Linked List (Task 3)
    static class HistoryNode {
        Book data;
        HistoryNode prev;
        HistoryNode next;

        public HistoryNode(Book data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    // ==================== TASK 1: SINGLY LINKED LIST ====================
    // Remove duplicate books from a sorted SLL in-place (O(1) space)
    public static BookNode removeDuplicates(BookNode head) {
        if (head == null) return null;

        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                // Bypass the duplicate node
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    // Helper method to display the SLL catalog
    public static void displayCatalog(BookNode head) {
        BookNode temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // ==================== TASK 2: RECURSION ====================
    // Recursively search books by partial title (case-insensitive) & return count
    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null) {
            return 0;
        }

        int match = 0;
        if (head.data.title.toLowerCase().contains(query.toLowerCase())) {
            System.out.println("Found: " + head.data);
            match = 1;
        }

        return match + searchByTitleRecursive(head.next, query);
    }

    // ==================== TASK 3: DOUBLY LINKED LIST ====================
    static class ReadingHistory {
        private HistoryNode head;
        private HistoryNode tail;

        // Insert viewed book at the end in O(1) time
        public void addHistory(Book book) {
            HistoryNode newNode = new HistoryNode(book);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Delete node matching bookId, handling head, tail, and middle cases
        public boolean removeHistory(int bookId) {
            HistoryNode current = head;

            while (current != null) {
                if (current.data.bookId == bookId) {
                    // Case 1: Only one node in the list
                    if (current == head && current == tail) {
                        head = tail = null;
                    }
                    // Case 2: Deleting the head node
                    else if (current == head) {
                        head = head.next;
                        head.prev = null;
                    }
                    // Case 3: Deleting the tail node
                    else if (current == tail) {
                        tail = tail.prev;
                        tail.next = null;
                    }
                    // Case 4: Deleting a middle node
                    else {
                        current.prev.next = current.next;
                        current.next.prev = current.prev;
                    }
                    return true;
                }
                current = current.next;
            }
            return false;
        }

        // Print browsing history from oldest to newest
        public void displayForward() {
            System.out.print("History (Forward): ");
            HistoryNode temp = head;
            while (temp != null) {
                System.out.print("[" + temp.data.bookId + "] " + temp.data.title);
                if (temp.next != null) System.out.print(" <-> ");
                temp = temp.next;
            }
            System.out.println();
        }

        // Print browsing history from newest to oldest
        public void displayBackward() {
            System.out.print("History (Backward): ");
            HistoryNode temp = tail;
            while (temp != null) {
                System.out.print("[" + temp.data.bookId + "] " + temp.data.title);
                if (temp.prev != null) System.out.print(" <-> ");
                temp = temp.prev;
            }
            System.out.println();
        }
    }

    // ==================== TASK 4: STACK (LIFO) ====================
    static class ReturnStack {
        private BookNode top;

        // Push: Add returned book to the top in O(1) time
        public void returnBook(Book book) {
            BookNode newNode = new BookNode(book);
            newNode.next = top;
            top = newNode;
        }

        // Pop: Remove and return the top book
        public Book processReturn() {
            if (top == null) {
                System.out.println("Drop-box is empty");
                return null;
            }
            Book poppedBook = top.data;
            top = top.next;
            return poppedBook;
        }

        // Peek: View the top book without removing it
        public Book peekTopReturn() {
            if (top == null) {
                return null;
            }
            return top.data;
        }
    }

    // ==================== TASK 5: QUEUE (FIFO) ====================
    static class ReservationQueue {
        private static class StudentNode {
            String studentName;
            StudentNode next;

            StudentNode(String studentName) {
                this.studentName = studentName;
                this.next = null;
            }
        }

        private StudentNode front;
        private StudentNode rear;

        // Enqueue: Add student to rear in O(1) time
        public void joinWaitlist(String studentName) {
            StudentNode newNode = new StudentNode(studentName);
            if (rear == null) {
                front = rear = newNode;
                return;
            }
            rear.next = newNode;
            rear = newNode;
        }

        // Dequeue: Remove and return student at front in O(1) time
        public String allocateBook() {
            if (front == null) {
                return null;
            }
            String allocatedStudent = front.studentName;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            return allocatedStudent;
        }

        // Print all students from front to rear
        public void displayWaitlist() {
            System.out.print("Current Waitlist: ");
            if (front == null) {
                System.out.println("Empty");
                return;
            }
            StudentNode temp = front;
            while (temp != null) {
                System.out.print(temp.studentName);
                if (temp.next != null) System.out.print(" -> ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        
        Book b1 = new Book(101, "Data Structures", "Mark", 400.0);
        Book b2 = new Book(101, "Data Structures", "Mark", 400.0); // Duplicate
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

        
        System.out.println("1. After Task 1 (Remove Duplicates — SLL):");
        head = removeDuplicates(head);
        System.out.println("Unique Catalog:");
        displayCatalog(head);
        System.out.println();

        // 2. Test Task 2: Recursive Search
        System.out.println("2. After Task 2 (Recursive Search for \"data\"):");
        System.out.println("Recursive Search Results for 'data':");
        int count = searchByTitleRecursive(head, "data");
        System.out.println("Total Matches Found: " + count);
        System.out.println();

        // 3. Test Task 3: Browsing History (DLL)
        System.out.println("3. After Task 3 (Browsing History — DLL):");
        ReadingHistory history = new ReadingHistory();
        history.addHistory(b1); // [101]
        history.addHistory(b3); // [102]
        history.addHistory(b5); // [104]
        history.removeHistory(102);
        history.displayForward();
        history.displayBackward();
        System.out.println();

        // 4. Test Task 4: Book Return Drop-Box (Stack)
        System.out.println("4. After Task 4 (Book Return Drop-Box — Stack):");
        ReturnStack dropBox = new ReturnStack();
        dropBox.returnBook(b1); // [101]
        dropBox.returnBook(b4); // [103]
        dropBox.returnBook(b6); // [105]
        System.out.println("Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println("Processed Return: " + dropBox.processReturn());
        System.out.println("Next Top of Drop-Box: " + dropBox.peekTopReturn());
        System.out.println();

        // 5. Test Task 5: Reservation Waitlist (Queue)
        System.out.println("5. After Task 5 (Reservation Waitlist — Queue):");
        ReservationQueue waitlist = new ReservationQueue();
        waitlist.joinWaitlist("Aarav");
        waitlist.joinWaitlist("Priya");
        waitlist.joinWaitlist("Rohan");
        String allocated = waitlist.allocateBook();
        System.out.println("Allocated book to: " + allocated);
        waitlist.displayWaitlist();
    }
} {
    
}
