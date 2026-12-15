package service;

import java.util.ArrayList;
import model.Book;

public class BookService {
    private ArrayList<Book> books = new ArrayList<>();

    public boolean addBook(Book book) {
        if (searchBook(book.getBookId()) != null) {
            return false;
        }
        books.add(book);
        return true;
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }

    public Book searchBook(String id) {
        for (Book book : books) {
            if (book.getBookId().equalsIgnoreCase(id)) {
                return book;
            }
        }
        return null;
    }

    public boolean updateBook(String id, String title, String author,
                              String category, int quantity) {
        Book book = searchBook(id);
        if (book == null) {
            return false;
        }
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        book.setQuantity(quantity);
        return true;
    }

    public boolean deleteBook(String id) {
        Book book = searchBook(id);
        if (book == null) {
            return false;
        }
        books.remove(book);
        return true;
    }
}
