package lp.bookstore.repository;

import lp.bookstore.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryBook extends JpaRepository<Book, Integer> {
}
