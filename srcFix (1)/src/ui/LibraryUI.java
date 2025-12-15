package ui;

import repository.*;
import model.*;
import service.*;   // import BookService, MemberService, LoanService, LibraryFacade

import java.util.Scanner;
import java.util.List;
import java.time.LocalDate;
import java.util.Optional;

public class LibraryUI {
    private final Scanner scanner = new Scanner(System.in);
    private final LibraryFacade svc; 

    public LibraryUI() {
        BookRep br = new InBookRep();
        MemberRep mr = new InMemberRep();
        LoanRep lr = new InLoanRep();
        svc = new LibraryFacade(br, mr, lr);

        seedData();
    }

    private void seedData() {
        try {
            svc.bookService.addBook(new Book("B1", "Clean Code", "Gilbert Tjandra", 2008, 3));
            svc.bookService.addBook(new Book("B2", "Effective Java", "Alfred Joshan", 2017, 2));
            svc.memberService.addMember(new Member("M1", "Shendrian", LocalDate.of(2020, 1, 10)));
            svc.memberService.addMember(new Member("M2", "Ken Philip", LocalDate.of(2021, 6, 5)));
        } catch (Exception e) {
            System.out.println("Seeding error: " + e.getMessage());
        }
    }

    public void start() {
        boolean exit = false;
        while (!exit) {
            showMenu();
            String choice = scanner.nextLine().trim();
            System.out.println("----------------------------------------");

            try {
                switch (choice) {
                    case "1": addBook(); break;
                    case "2": listBooks(); break;
                    case "3": updateBook(); break;
                    case "4": deleteBook(); break;
                    case "5": searchBooks(); break;
                    case "6": addMember(); break;
                    case "7": listMembers(); break;
                    case "8": loanBook(); break;
                    case "9": returnBook(); break;
                    case "10": listLoans(); break;
                    case "0": exit = true; break;
                    default: System.out.println("⚠ Invalid option, please try again.");
                }
            } catch (Exception e) {
                System.out.println("❌ Error: " + e.getMessage());
            }

            if (!exit) {
                System.out.println("\nPress [Enter] to continue...");
                scanner.nextLine();
            }
        }
        System.out.println("Goodbye! Have a nice day.");
    }

    private void showMenu() {
        System.out.println("\n========================================");
        System.out.println("      UNIVERSITY LIBRARY SYSTEM");
        System.out.println("========================================");
        System.out.println("[1] Add Book           [6] Add Member");
        System.out.println("[2] List Books         [7] List Members");
        System.out.println("[3] Update Book        [8] Loan Book");
        System.out.println("[4] Delete Book        [9] Return Book");
        System.out.println("[5] Search Books       [10] List Loans");
        System.out.println("[0] Exit");
        System.out.println("----------------------------------------");
        System.out.print(">> Choose menu: ");
    }

    private String prompt(String msg) {
        System.out.print(msg + ": ");
        return scanner.nextLine().trim();
    }

    private int promptInt(String msg) {
        while (true) {
            try {
                System.out.print(msg + ": ");
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("⚠ Invalid input! Please enter a number.");
            }
        }
    }

    // === Book operations ===
    private void addBook() {
        System.out.println("=== Add New Book ===");
        String id = prompt("ID");
        String title = prompt("Title");
        String author = prompt("Author");
        int year = promptInt("Year");
        int copies = promptInt("Copies");
        svc.bookService.addBook(new Book(id, title, author, year, copies));
        System.out.println("✔ Book added successfully!");
    }

    private void listBooks() {
        List<Book> books = svc.bookService.listBooks();
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("Sort by: [1] Title  [2] Year  [Enter] None");
        String s = scanner.nextLine().trim();
        if (s.equals("1")) svc.bookService.sortByTitle(books);
        else if (s.equals("2")) svc.bookService.sortByYear(books);
        System.out.println("\n--- Book List ---");
        for (Book b : books) System.out.println(b);
    }

    private void updateBook() {
        String id = prompt("Enter Book ID to update");
        Optional<Book> ob = svc.bookService.findBook(id);
        if (!ob.isPresent()) {
            System.out.println("❌ Book not found.");
            return;
        }
        Book b = ob.get();
        System.out.println("Leave blank to keep current value.");
        String title = prompt("New Title (" + b.getTitle() + ")");
        if (!title.isEmpty()) b.setTitle(title);
        String author = prompt("New Author (" + b.getAuthor() + ")");
        if (!author.isEmpty()) b.setAuthor(author);
        String yearStr = prompt("New Year (" + b.getYear() + ")");
        if (!yearStr.isEmpty()) {
            try { b.setYear(Integer.parseInt(yearStr)); }
            catch (NumberFormatException e) { System.out.println("⚠ Invalid year, keeping old value."); }
        }
        svc.bookService.updateBook(b);
        System.out.println("✔ Book updated.");
    }

    private void deleteBook() {
        String id = prompt("Enter Book ID to delete");
        if (svc.bookService.deleteBook(id)) System.out.println("✔ Book deleted.");
        else System.out.println("❌ Book not found.");
    }

    private void searchBooks() {
        System.out.println("Search by: [1] Title  [2] Author");
        String mode = prompt("Choose");
        String query = prompt("Search Keyword");
        List<Book> res;
        if (mode.equals("2")) res = svc.bookService.searchByAuthor(query);
        else res = svc.bookService.searchByTitle(query);
        if (res.isEmpty()) System.out.println("No books found.");
        else res.forEach(System.out::println);
    }

    // === Member operations ===
    private void addMember() {
        System.out.println("=== Add New Member ===");
        String id = prompt("ID");
        String name = prompt("Name");
        svc.memberService.addMember(new Member(id, name, LocalDate.now()));
        System.out.println("✔ Member added successfully.");
    }

    private void listMembers() {
        System.out.println("--- Member List ---");
        svc.memberService.listMembers().forEach(System.out::println);
    }

    // === Loan operations ===
    private void loanBook() {
        System.out.println("=== Borrow Book ===");
        String bid = prompt("Book ID");
        String mid = prompt("Member ID");
        Loan loan = svc.loanService.loanBook(bid, mid);
        System.out.println("✔ Loan created successfully! Loan ID: " + loan.getId());
    }

    private void returnBook() {
        System.out.println("=== Return Book ===");
        String lid = prompt("Loan ID");
        Loan loan = svc.loanService.returnBook(lid);
        System.out.println("✔ Book returned successfully on " + loan.getReturnDate());
    }

    private void listLoans() {
        System.out.println("--- Loan History ---");
        List<Loan> loans = svc.loanService.listLoans();
        if (loans.isEmpty()) System.out.println("No loan history.");
        else loans.forEach(System.out::println);
    }

    public static void main(String[] args) {
        new LibraryUI().start();
    }
}