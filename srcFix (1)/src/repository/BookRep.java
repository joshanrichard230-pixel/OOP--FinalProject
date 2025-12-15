package repository;

import model.Book;

public interface BookRep extends CrudRep<Book> {
    Book findByTitle(String title);
}
