package model;

public class Book extends LibraryItem {
    private String author;
    private String category;
    private int quantity;

    public Book(String bookId, String title, String author,
                String category, int quantity) {
        super(bookId, title);
        this.author = author;
        this.category = category;
        this.quantity = quantity;
    }

    public String getBookId() {
        return getItemId();
    }

    public String getAuthor() {
        return author;
    }

    public String getCategory() {
        return category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public void displayDetails() {
        System.out.println("Book ID: " + getBookId());
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + author);
        System.out.println("Category: " + category);
        System.out.println("Quantity: " + quantity);
    }
}
