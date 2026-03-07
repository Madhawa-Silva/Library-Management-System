package repository.custom;

import model.Books.BookDetail;
import model.Books.Book;
import model.Books.BookCopies;
import model.TM.Book.BookTM;
import model.TM.Book.BookUpdateTM;
import repository.CrudRepository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface BookRepository extends CrudRepository<Book, String> {
    List<BookTM> getTableData() throws SQLException;
    String getLastBookCopyId();
    List<BookUpdateTM> getAllBookDetails();
    boolean updateCopies(List<BookUpdateTM> bookDetailList , Connection connection) throws SQLException;
    boolean createCopies(List<BookCopies> copiesList , Connection connection) throws SQLException;

    BookDetail issueBookDetails(String copyid) throws SQLException;



}
