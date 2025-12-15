package service;

import repository.BookRep;
import model.Book;

import java.util.*;

public class BookService {
    private final BookRep bookRep;

    public BookService(BookRep bookRep) {
        this.bookRep = bookRep;
    }

    public void addBook(Book book) {
        bookRep.save(book);
    }

    public List<Book> listBooks() {
        return bookRep.findAll();
    }

    public Optional<Book> findBook(String id) {
        return bookRep.findById(id);
    }

    public void updateBook(Book book) {
        bookRep.update(book);
    }

    public boolean deleteBook(String id) {
        bookRep.delete(id);
        return !bookRep.findById(id).isPresent();
    }

    public List<Book> searchByTitle(String title) {
        List<Book> all = bookRep.findAll();
        List<Book> result = new ArrayList<>();
        for (Book b : all) {
            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    public List<Book> searchByAuthor(String author) {
        List<Book> all = bookRep.findAll();
        List<Book> result = new ArrayList<>();
        for (Book b : all) {
            if (b.getAuthor().toLowerCase().contains(author.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    public void sortByTitle(List<Book> books) {
        books.sort(Comparator.comparing(Book::getTitle));
    }

    public void sortByYear(List<Book> books) {
        books.sort(Comparator.comparing(Book::getYear));
    }
}