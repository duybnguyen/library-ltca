package com.pluralsight;
import java.util.Scanner;

public class HomeScreen {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Book[] books = new Book[20];

        books[0] = new Book(1, "978-0451524935", "1984");
        books[1] = new Book(2, "978-0061120084", "To Kill a Mockingbird");
        books[2] = new Book(3, "978-0743273565", "The Great Gatsby");
        books[3] = new Book(4, "978-1501124020", "The Catcher in the Rye");
        books[4] = new Book(5, "978-0141439600", "Pride and Prejudice");
        books[5] = new Book(6, "978-0316769488", "Of Mice and Men");
        books[6] = new Book(7, "978-0544003415", "The Hobbit");
        books[7] = new Book(8, "978-0553386790", "Fahrenheit 451");
        books[8] = new Book(9, "978-0060850524", "Brave New World");
        books[9] = new Book(10, "978-0140449136", "Crime and Punishment");
        books[10] = new Book(11, "978-0140449266", "The Odyssey");
        books[11] = new Book(12, "978-0142437230", "Moby Dick");
        books[12] = new Book(13, "978-0064404990", "The Lion, the Witch and the Wardrobe");
        books[13] = new Book(14, "978-0439708180", "Harry Potter and the Sorcerer’s Stone");
        books[14] = new Book(15, "978-0062315007", "The Alchemist");
        books[15] = new Book(16, "978-1451673319", "The Grapes of Wrath");
        books[16] = new Book(17, "978-0385490818", "The Handmaid’s Tale");
        books[17] = new Book(18, "978-0156012195", "The Little Prince");
        books[18] = new Book(19, "978-0060850524", "Animal Farm");
        books[19] = new Book(20, "978-1503290565", "Frankenstein");


        boolean running = true;

        while (running) {
            System.out.println("\n===== BOOK STORE HOME =====");
            System.out.println("1. Show Available Books");
            System.out.println("2. Show Checked Out Books");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    showAvailableBooks(books, scanner);
                    break;
                case 2:
                    showCheckedOutBooks(books, scanner);
                    break;
                case 3:
                    running = false;
                    System.out.println("Exiting the system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

        scanner.close();
    }

    private static void showAvailableBooks(Book[] books, Scanner scanner) {
        System.out.println("\n===== AVAILABLE BOOKS =====");
        boolean hasAvailable = false;
        for (Book b : books) {
            if (!b.isCheckedOut()) {
                System.out.println(b.getId() + ". " + b.getIsbn() + " - " + b.getTitle());
                hasAvailable = true;
            }
        }

        if (!hasAvailable) {
            System.out.println("No books are currently available.");
            return;
        }

        System.out.print("\nEnter C to check out, or X to go back: ");
        int id = Integer.parseInt(scanner.nextLine());

        if (id == 0) return;

        Book selected = findBookById(books, id);
        if (selected != null && !selected.isCheckedOut()) {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();
            selected.checkOut(name);
        } else {
            System.out.println("Invalid selection or book already checked out.");
        }
    }

    private static void showCheckedOutBooks(Book[] books, Scanner scanner) {
        System.out.println("\n===== CHECKED OUT BOOKS =====");
        boolean hasCheckedOut = false;
        for (Book b : books) {
            if (b.isCheckedOut()) {
                System.out.println(b.getId() + ". " + b.getIsbn() + " - " + b.getTitle() + " (Checked out to: " + b.getCheckedOutTo() + ")");
                hasCheckedOut = true;
            }
        }

        if (!hasCheckedOut) {
            System.out.println("No books are currently checked out.");
            return;
        }

        System.out.print("\nEnter 'C' to check in a book, or 'X' to go back: ");
        String input = scanner.nextLine().toUpperCase();

        if (input.equals("C")) {
            System.out.print("Enter the book ID to check in: ");
            int id = Integer.parseInt(scanner.nextLine());
            Book selected = findBookById(books, id);
            if (selected != null && selected.isCheckedOut()) {
                selected.checkIn();
            } else {
                System.out.println("Invalid book ID or book not checked out.");
            }
        }
    }

    private static Book findBookById(Book[] books, int id) {
        for (Book b : books) {
            if (b.getId() == id) {
                return b;
            }
        }
        return null;
    }
}
