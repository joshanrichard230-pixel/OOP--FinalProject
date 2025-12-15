package repository;

import model.Book;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InBookRep implements BookRep {
    private final List<Book> books = new ArrayList<>();

    @Override
    public void save(Book book) {
        if (book == null) {
            System.out.println("Error: Cannot save null book.");
            return;
        }
        books.add(book);
        System.out.println("Book saved: " + book.getId());
    }

    @Override
    public Optional<Book> findById(String id) {
        return books.stream()
                .filter(b -> b.getId().equalsIgnoreCase(id))
                .findFirst();
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    @Override
    public void update(Book newBookData) {
        Optional<Book> existingBook = findById(newBookData.getId());

        if (existingBook.isPresent()) {
            Book book = existingBook.get();
            book.setTitle(newBookData.getTitle());
            book.setAuthor(newBookData.getAuthor());
            book.setYear(newBookData.getYear());
            book.setCopies(newBookData.getCopies());
            System.out.println("Book updated: " + book.getId());
        } else {
            System.out.println("Warning: Book with ID " + newBookData.getId() + " not found for update.");
        }
    }

    @Override
    public void delete(String id) {
        Optional<Book> book = findById(id);
        if (book.isPresent()) {
            books.remove(book.get());
            System.out.println("Book deleted: " + id);
        } else {
            System.out.println("Warning: Cannot delete. Book ID " + id + " not found.");
        }
    }

    @Override
    public Book findByTitle(String title) {
        return books.stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .findFirst()
                .orElse(null);
    }
}
