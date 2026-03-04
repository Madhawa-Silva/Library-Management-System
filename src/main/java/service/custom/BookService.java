package service.custom;


import model.Books.BookDetail;
import model.Books.Book;
import model.TM.Book.BookTM;
import model.TM.Book.BookUpdateTM;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface BookService extends SuperService {
    boolean addBookAndCopies(Book book , int qty , String condition) throws SQLException;
    boolean deleteBook(String isbn);
    Book searchBookById(String id);
    List<Book> getAll();
    List<BookTM> getAllTM() throws SQLException;
    String generateBookCopyId();
    List<BookUpdateTM> getAllBookDetailsTM();
    boolean updateBookAndCopies(Book book , List<BookUpdateTM> bookDetailList) ;
    BookDetail getBookDetailsForIssue(String copyid) throws SQLException;

    List<String> getAllBookId();
}
