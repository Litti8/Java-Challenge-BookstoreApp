package lp.bookstore;

import lp.bookstore.model.Book;
import lp.bookstore.service.ServiceBook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

@Component
public class FormBook extends JFrame {

    ServiceBook serviceBook;
    private JPanel panel;
    private JTable bookTable;
    private JTextField idText;
    private JTextField bookTextTextField;
    private JTextField authorTextTextField;
    private JTextField priceTextTextField;
    private JTextField stockTextTextField;
    private JButton addButton;
    private JButton updateButton;
    private JButton deleteButton;
    private DefaultTableModel tableBookModel;

    @Autowired
    public FormBook(ServiceBook serviceBook){

        this.serviceBook = serviceBook;
        startForm();
        cleanForm();
        addButton.addActionListener(actionEvent -> addBook());
        bookTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                super.mouseClicked(e);
                loadSelectedBook();
            }
        });
        updateButton.addActionListener(actionEvent -> editBook());
        deleteButton.addActionListener(actionEvent -> deleteBook());
    }

    private void startForm() {

        setContentPane(panel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setSize(900, 700);
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Dimension displaySize = toolkit.getScreenSize();
        int x = (displaySize.width - getWidth() / 2);
        int y = (displaySize.height - getHeight() / 2);
        setLocation(x, y);

    }

    private void deleteBook() {

        int row = bookTable.getSelectedRow();
        if(row != -1) {

            String idBook = bookTable.getModel().getValueAt(row, 0).toString();
            Book book = new Book();
            book.setIdBook(Integer.parseInt(idBook));

            serviceBook.deleteBook(book);
            showMessage("Book wit id: " + idBook + " has been deleted.");
            cleanForm();
            displayBooks();
        } else {

            showMessage("No book was selected for removal.");
        }
    }

    private void addBook() {

        // read form values
        if(bookTextTextField.getText().isEmpty()) {
            showMessage("Insert the name of the book, please");
            bookTextTextField.requestFocusInWindow();
            return;
        }
        try {
            var bookName = bookTextTextField.getText();
            var author = authorTextTextField.getText();
            var price = Double.parseDouble(priceTextTextField.getText());
            var stock = Integer.parseInt(stockTextTextField.getText());

            // Create book object
            Book book = new Book(null, bookName, author, price, stock);

            this.serviceBook.saveBook(book);
            showMessage("A book has been added..");

            cleanForm();
            displayBooks();
        } catch (NumberFormatException e) {
            showMessage("Either the price or the stock must be valid numeric values.");
        }

    }

    private void loadSelectedBook() {

        var line = bookTable.getSelectedRow();
        if(line != -1) {
            String idBook = bookTable.getModel().getValueAt(line, 0).toString();
            idText.setText(idBook);

            String bookName =
                    bookTable.getModel().getValueAt(line, 1).toString();
            bookTextTextField.setText(bookName);

            String author =
                    bookTable.getModel().getValueAt(line, 2).toString();
            authorTextTextField.setText(author);

            String price =
                    bookTable.getModel().getValueAt(line, 3).toString();
            priceTextTextField.setText(price);

            String stock =
                    bookTable.getModel().getValueAt(line, 4).toString();
            stockTextTextField.setText(stock);
        }
    }

    private void editBook() {

        if(this.idText.getText().isEmpty()){
            showMessage("You must select a record, please");

        }else {

            if(bookTextTextField.getText().isEmpty()){
                showMessage("Enter name of the book, please");
                bookTextTextField.requestFocusInWindow();
                return;
            }

            try {
                int idBook = Integer.parseInt(idText.getText());
                var bookName = bookTextTextField.getText();
                var author = authorTextTextField.getText();
                var price = Double.parseDouble(priceTextTextField.getText());
                var stock = Integer.parseInt(stockTextTextField.getText());

                Book book = new Book(idBook, bookName, author, price, stock);

                this.serviceBook.saveBook(book);
                showMessage("A book has been Updated..");
                cleanForm();
                displayBooks();
            } catch (NumberFormatException e) {
                showMessage("Either the price or the stock must be valid numeric values.");
            }
        }
    }

    private void cleanForm() {
        idText.setText("");
        bookTextTextField.setText("");
        authorTextTextField.setText("");
        priceTextTextField.setText("");
        stockTextTextField.setText("");
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);

    }

    private void createUIComponents() {
        // TODO: place custom component creation code here
        //  create the hidden variable for the ID.
        idText = new JTextField("");
        idText.setVisible(false);


        this.tableBookModel = new DefaultTableModel(0, 5){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        String[] headers = {"Id", "Book", "Author", "Price", "Stock"};
        this.tableBookModel.setColumnIdentifiers(headers);

        this.bookTable = new JTable(tableBookModel);

        bookTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        displayBooks();
    }

    private void displayBooks() {

        //clean the table
        tableBookModel.setRowCount(0);

        // get books
        var books = serviceBook.getBooks();
        books.forEach((book)->{

            Object[] bookRow = {
                 book.getIdBook(),
                 book.getBookName(),
                 book.getAuthor(),
                 book.getPrice(),
                 book.getStock()
            };

            this.tableBookModel.addRow(bookRow);
        });
    }
}
