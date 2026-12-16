package session06;

public class LibraryDesk {

    public static void main(String[] args) {

        // Task 1: Create 5 books using parameterized constructor

        Book b1 = new Book(101, "Java Basics", "James", 350, 3);

        Book b2 = new Book(102, "Python Guide", "John", 250, 2);

        Book b3 = new Book(103, "Database System", "Kumar", 400, 4);

        Book b4 = new Book(104, "Web Technology", "David", 200, 1);

        Book b5 = new Book(105, "Adventure World", "Robert", 550, 5);

        // Create 1 book using default constructor

        Book b6 = new Book();

        System.out.println("Task 1: Book Details");

        System.out.println(b1.bookId + " " + b1.title + " " + b1.author
                + " " + b1.price + " " + b1.copiesAvailable);

        System.out.println(b2.bookId + " " + b2.title + " " + b2.author
                + " " + b2.price + " " + b2.copiesAvailable);

        System.out.println(b3.bookId + " " + b3.title + " " + b3.author
                + " " + b3.price + " " + b3.copiesAvailable);

        System.out.println(b4.bookId + " " + b4.title + " " + b4.author
                + " " + b4.price + " " + b4.copiesAvailable);

        System.out.println(b5.bookId + " " + b5.title + " " + b5.author
                + " " + b5.price + " " + b5.copiesAvailable);

        System.out.println(b6.bookId + " " + b6.title + " " + b6.author
                + " " + b6.price + " " + b6.copiesAvailable);


        // Task 2: Copy constructor

        System.out.println("\nTask 2: Second Edition");

        Book b7 = new Book(b1);

        b7.title = b7.title + " - 2nd Edition";
        b7.price = b7.price + 50;

        System.out.println("Original Book: " + b1.title
                + " Price: " + b1.price);

        System.out.println("Second Edition: " + b7.title
                + " Price: " + b7.price);

        System.out.println("\nTask 3: Issue Book");


        if (b1.issueBook()) {

            System.out.println("One book issued: " + b1.title);

        } else {

            System.out.println("Book not available");
        }

        System.out.println("Available Copies: " + b1.copiesAvailable);


        if (b2.issueBook(2)) {

            System.out.println("Two books issued: " + b2.title);

        } else {

            System.out.println("Books not available");
        }

        System.out.println("Available Copies: " + b2.copiesAvailable);


        if (b2.issueBook(5)) {

            System.out.println("Five books issued: " + b2.title);

        } else {

            System.out.println("Not enough copies available");
        }

        System.out.println("Available Copies: " + b2.copiesAvailable);

        System.out.println("\nTask 4: Member Details");

        Member m1 = new Member("Meena Trivedi");

        Member m2 = new Member("Rahul Shah");

        Member m3 = new Member("Amit Patel", "Surat");

        Member m4 = new Member("Priya Shah", "Valsad");

        System.out.println(m1.memberId + " " + m1.memberName
                + " " + m1.city);

        System.out.println(m2.memberId + " " + m2.memberName
                + " " + m2.city);

        System.out.println(m3.memberId + " " + m3.memberName
                + " " + m3.city);

        System.out.println(m4.memberId + " " + m4.memberName
                + " " + m4.city);

    }
}
