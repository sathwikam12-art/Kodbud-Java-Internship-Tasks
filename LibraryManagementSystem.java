import java.util.ArrayList;
import java.util.Scanner;

// Book Class
class Book {

    int bookId;
    String title;
    String author;

    // Constructor
    Book(int bookId, String title, String author) {

        this.bookId = bookId;
        this.title = title;
        this.author = author;
    }

    // Display Book Details
    void displayBook() {

        System.out.println("----------------------------------");
        System.out.println("Book ID   : " + bookId);
        System.out.println("Title     : " + title);
        System.out.println("Author    : " + author);
        System.out.println("----------------------------------");
    }
}

// Main Class
public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Book> books = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n======================================");
            System.out.println("      LIBRARY MANAGEMENT SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add New Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            sc.nextLine();

            switch(choice) {

                // Add Book
                case 1:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    books.add(new Book(id, title, author));

                    System.out.println("\nBook Added Successfully!");
                    break;

                // Display All Books
                case 2:

                    if(books.isEmpty()) {

                        System.out.println("\nNo Books Available.");
                    }

                    else {

                        System.out.println("\n========== BOOK LIST ==========");

                        for(Book book : books) {

                            book.displayBook();
                        }
                    }

                    break;

                // Search Book
                case 3:

                    System.out.print("Enter Book Title to Search: ");
                    String searchTitle = sc.nextLine();

                    boolean found = false;

                    for(Book book : books) {

                        if(book.title.equalsIgnoreCase(searchTitle)) {

                            System.out.println("\nBook Found!");

                            book.displayBook();

                            found = true;
                            break;
                        }
                    }

                    if(!found) {

                        System.out.println("\nBook Not Found.");
                    }

                    break;

                // Remove Book
                case 4:

                    System.out.print("Enter Book Title to Remove: ");
                    String removeTitle = sc.nextLine();

                    boolean removed = false;

                    for(Book book : books) {

                        if(book.title.equalsIgnoreCase(removeTitle)) {

                            books.remove(book);

                            System.out.println("\nBook Removed Successfully!");

                            removed = true;
                            break;
                        }
                    }

                    if(!removed) {

                        System.out.println("\nBook Not Found.");
                    }

                    break;

                // Exit
                case 5:

                    System.out.println("\nThank You for Using Library Management System!");
                    break;

                default:

                    System.out.println("\nInvalid Choice.");
            }

        } while(choice != 5);

        sc.close();
    }
}