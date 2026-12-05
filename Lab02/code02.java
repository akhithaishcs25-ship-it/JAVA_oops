class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int tcount = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        Book.tcount++;
    }

    void display() {
        System.out.println("ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Price: " + price);
    }

    boolean search(int searchId) {
        return this.bookId == searchId;
    }

    boolean search(String searchTitle) {
        return this.title.equalsIgnoreCase(searchTitle);
    }

    Book getCostly(Book nextBook) {
        if (this.price > nextBook.price) {
            return this;
        } else {
            return nextBook;
        }
    }
}

public class code02 {
    public static void main(String args[]) {
        Book b1 = new Book(101, "Java Programming", "James Gosling", 450);
        Book b2 = new Book(102, "Python Basics", "Guido Rossum", 550);
        Book b3 = new Book(103, "C Programming", "Dennis Ritchie", 350);

        System.out.println("--- All Books ---");
        b1.display();
        b2.display();
        b3.display();

        System.out.println("\n--- Searching by ID ---");
        int targetId = 102;
        if (b1.search(targetId)) {
            b1.display();
        } else if (b2.search(targetId)) {
            b2.display();
        } else if (b3.search(targetId)) {
            b3.display();
        } else {
            System.out.println("Book id not found");
        }

        System.out.println("\n--- Searching by Title ---");
        String searchT = "Java Programming";
        if (b1.search(searchT)) {
            b1.display();
        } else if (b2.search(searchT)) {
            b2.display();
        } else if (b3.search(searchT)) {
            b3.display();
        } else {
            System.out.println("Book title not found");
        }

        System.out.println("\n--- Price Comparison ---");
        Book expensive = b1.getCostly(b2);
        System.out.print("The costly item is -> ");
        expensive.display();
    }
}
