package service.custom;


import model.Book;
import model.BookCopies;
import model.TM.BookTM;
import model.TM.BookUpdateTM;
import service.SuperService;
import java.util.List;

public interface BookService extends SuperService {
    boolean addBook(Book book , int qty , String condition);
    boolean deleteBook(String isbn);
    Book searchBookById(String id);
    List<Book> getAll();
    List<BookTM> getAllTM();
    String generateBookCopyId();

    List<BookUpdateTM> getAllUpdateTM();
}
