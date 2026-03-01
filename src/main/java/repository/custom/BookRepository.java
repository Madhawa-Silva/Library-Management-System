package repository.custom;

import model.Book;
import model.BookCopies;
import model.Member;
import model.TM.BookTM;
import model.TM.BookUpdateTM;
import repository.CrudRepository;

import java.util.List;

public interface BookRepository extends CrudRepository<Book, String> {
    List<BookTM> getTableData();
    String getLastBookCopyId();
    public boolean saveBookWithCopies(Book book, List<BookCopies> copiesList);
    List<BookUpdateTM> getUpdateTableData();
}
