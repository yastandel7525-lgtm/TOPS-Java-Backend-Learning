package session06;

public class Book {

    int bookId;
    String title;
    String author;
    double price;
    int copiesAvailable;

    static String libraryName = "City Central Library";

    

    Book() {

        title = "Untitled";
        author = "Unknown";
        price = 0;
        copiesAvailable = 1;
    }



    Book(int bookId, String title, String author, double price,
            int copiesAvailable) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        this.copiesAvailable = copiesAvailable;
    }



    Book(Book other) {

        this.bookId = other.bookId;
        this.title = other.title;
        this.author = other.author;
        this.price = other.price;
        this.copiesAvailable = other.copiesAvailable;
    }


    boolean issueBook() {

        return issueBook(1);
    }



    boolean issueBook(int copies) {

        if (copies > 0 && copiesAvailable >= copies) {

            copiesAvailable = copiesAvailable - copies;
            return true;

        } else {

            return false;
        }
    }



    void returnBook() {

        copiesAvailable++;
    }



    double calculateFine(int daysLate) {

        double fine;

        if (daysLate <= 7) {

            fine = daysLate * 2;

        } else {

            fine = 14 + (daysLate - 7) * 5;
        }

        return fine;
    }



    static int totalCopies(Book[] shelf) {

        int total = 0;

        for (int i = 0; i < shelf.length; i++) {

            total = total + shelf[i].copiesAvailable;
        }

        return total;
    }
}
