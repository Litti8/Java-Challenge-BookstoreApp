package lp.bookstore.service;

import lp.bookstore.model.Book;
import lp.bookstore.repository.RepositoryBook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServiceBook implements IServiceBook{

    @Autowired
    private RepositoryBook repositoryBook;

    @Override
    public List<Book> getBooks() {
        return repositoryBook.findAll();
    }

    @Override
    public Book findBookById(Integer idBook) {

        return repositoryBook.findById(idBook).orElse(null);
    }

    @Override
    public void saveBook(Book book) {

        repositoryBook.save(book);
    }

    @Override
    public void deleteBook(Book book) {

        repositoryBook.delete(book);
    }
}
