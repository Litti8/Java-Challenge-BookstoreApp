package lp.bookstore.service;

import lp.bookstore.model.Book;

import java.util.List;

public interface IServiceBook {

    public List<Book> getBooks();

    public Book findBookById(Integer IdBook);

    public void saveBook(Book book);

    public void deleteBook(Book book);
}
