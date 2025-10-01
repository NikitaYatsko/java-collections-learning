import entity.Book;

import java.util.ArrayList;
import java.util.List;

public class BookService {
    private final List<Book> books = new ArrayList<>();


    public void addBook(Book bookToAdd) {
        books.add(bookToAdd);
    }

    public List<Book> getBooks() {
        return books;
    }

    public Book getBookById(Integer id) {
        return books.stream().filter(
                        book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void deleteBook(Integer id) {
        books.removeIf(book -> book.getId().equals(id));
    }


}
