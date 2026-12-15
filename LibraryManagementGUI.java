package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Book;
import service.BookService;

public class LibraryManagementGUI extends JFrame {
    private JTextField txtId, txtTitle, txtAuthor, txtCategory, txtQuantity;
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private BookService bookService;

    private final Color NAVY = new Color(25, 43, 69);
    private final Color TEAL = new Color(22, 150, 145);
    private final Color BACKGROUND = new Color(242, 246, 250);

    public LibraryManagementGUI() {
        bookService = new BookService();

        setTitle("Library Management System");
        setSize(1120, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(18, 18));
        mainPanel.setBackground(BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(18, 22, 18, 22));

        JLabel heading = new JLabel("LIBRARY MANAGEMENT SYSTEM");
        heading.setFont(new Font("Arial", Font.BOLD, 27));
        heading.setForeground(NAVY);
        heading.setBorder(BorderFactory.createEmptyBorder(5, 4, 10, 4));
        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(18, 0));
        centerPanel.setOpaque(false);

        JPanel formPanel = new JPanel(new GridLayout(0, 1, 8, 8));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 228, 235)),
                BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        formPanel.setPreferredSize(new Dimension(320, 0));

        JLabel formTitle = new JLabel("Book Information");
        formTitle.setFont(new Font("Arial", Font.BOLD, 19));
        formTitle.setForeground(NAVY);
        formPanel.add(formTitle);

        formPanel.add(new JLabel("Book ID"));
        txtId = createField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Book Title"));
        txtTitle = createField();
        formPanel.add(txtTitle);

        formPanel.add(new JLabel("Author"));
        txtAuthor = createField();
        formPanel.add(txtAuthor);

        formPanel.add(new JLabel("Category"));
        txtCategory = createField();
        formPanel.add(txtCategory);

        formPanel.add(new JLabel("Quantity"));
        txtQuantity = createField();
        formPanel.add(txtQuantity);

        JPanel tablePanel = new JPanel(new BorderLayout(8, 8));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 228, 235)),
                BorderFactory.createEmptyBorder(14, 14, 14, 14)));

        JLabel recordsTitle = new JLabel("Book Records");
        recordsTitle.setFont(new Font("Arial", Font.BOLD, 19));
        recordsTitle.setForeground(NAVY);
        tablePanel.add(recordsTitle, BorderLayout.NORTH);

        String[] columns = {"Book ID", "Title", "Author", "Category", "Quantity"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        bookTable = new JTable(tableModel);
        bookTable.setRowHeight(27);
        bookTable.setFont(new Font("Arial", Font.PLAIN, 13));
        bookTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        bookTable.getTableHeader().setBackground(NAVY);
        bookTable.getTableHeader().setForeground(Color.WHITE);
        bookTable.setSelectionBackground(new Color(205, 235, 232));

        JScrollPane scrollPane = new JScrollPane(bookTable);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        centerPanel.add(formPanel, BorderLayout.WEST);
        centerPanel.add(tablePanel, BorderLayout.CENTER);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
        buttonPanel.setOpaque(false);

        JButton btnAdd = createButton("Add Book", TEAL);
        JButton btnSearch = createButton("Search", NAVY);
        JButton btnUpdate = createButton("Update", new Color(67, 112, 175));
        JButton btnDelete = createButton("Delete", new Color(190, 70, 70));
        JButton btnClear = createButton("Clear", new Color(105, 115, 125));

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        btnAdd.addActionListener(e -> addBook());
        btnSearch.addActionListener(e -> searchBook());
        btnUpdate.addActionListener(e -> updateBook());
        btnDelete.addActionListener(e -> deleteBook());
        btnClear.addActionListener(e -> clearFields());

        bookTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedBook();
            }
        });

        setVisible(true);
    }

    private JTextField createField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 14));
        field.setPreferredSize(new Dimension(200, 32));
        return field;
    }

    private JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private boolean validateFields() {
        if (txtId.getText().trim().isEmpty()
                || txtTitle.getText().trim().isEmpty()
                || txtAuthor.getText().trim().isEmpty()
                || txtCategory.getText().trim().isEmpty()
                || txtQuantity.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return false;
        }

        try {
            int quantity = Integer.parseInt(txtQuantity.getText().trim());
            if (quantity < 0) {
                JOptionPane.showMessageDialog(this, "Quantity cannot be negative.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid whole number for quantity.");
            return false;
        }
        return true;
    }

    private void addBook() {
        if (!validateFields()) return;

        Book book = new Book(
                txtId.getText().trim(),
                txtTitle.getText().trim(),
                txtAuthor.getText().trim(),
                txtCategory.getText().trim(),
                Integer.parseInt(txtQuantity.getText().trim())
        );

        if (bookService.addBook(book)) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Book added successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Book ID already exists!");
        }
    }

    private void searchBook() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Book ID.");
            return;
        }

        Book book = bookService.searchBook(id);
        if (book == null) {
            JOptionPane.showMessageDialog(this, "Book not found!");
            return;
        }

        txtTitle.setText(book.getTitle());
        txtAuthor.setText(book.getAuthor());
        txtCategory.setText(book.getCategory());
        txtQuantity.setText(String.valueOf(book.getQuantity()));
        JOptionPane.showMessageDialog(this, "Book found successfully!");
    }

    private void updateBook() {
        if (!validateFields()) return;

        boolean updated = bookService.updateBook(
                txtId.getText().trim(),
                txtTitle.getText().trim(),
                txtAuthor.getText().trim(),
                txtCategory.getText().trim(),
                Integer.parseInt(txtQuantity.getText().trim())
        );

        if (updated) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Book updated successfully!");
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Book not found!");
        }
    }

    private void deleteBook() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Book ID.");
            return;
        }

        Book book = bookService.searchBook(id);
        if (book == null) {
            JOptionPane.showMessageDialog(this, "Book not found!");
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this, "Are you sure you want to delete this book?",
                "Delete Confirmation", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION) {
            bookService.deleteBook(id);
            refreshTable();
            JOptionPane.showMessageDialog(this, "Book deleted successfully!");
            clearFields();
        }
    }

    private void clearFields() {
        txtId.setText("");
        txtTitle.setText("");
        txtAuthor.setText("");
        txtCategory.setText("");
        txtQuantity.setText("");
        bookTable.clearSelection();
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Book book : bookService.getAllBooks()) {
            Object[] row = {
                    book.getBookId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getCategory(),
                    book.getQuantity()
            };
            tableModel.addRow(row);
        }
    }

    private void loadSelectedBook() {
        int row = bookTable.getSelectedRow();
        if (row >= 0) {
            txtId.setText(tableModel.getValueAt(row, 0).toString());
            txtTitle.setText(tableModel.getValueAt(row, 1).toString());
            txtAuthor.setText(tableModel.getValueAt(row, 2).toString());
            txtCategory.setText(tableModel.getValueAt(row, 3).toString());
            txtQuantity.setText(tableModel.getValueAt(row, 4).toString());
        }
    }
}
