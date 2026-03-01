package repository.custom.impl;

import DB.DBConnection;
import model.Book;
import model.BookCopies;
import model.Member;
import model.TM.BookTM;
import model.TM.BookUpdateTM;
import repository.custom.BookRepository;
import utill.CrudUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookRepositoryImpl implements BookRepository {
    @Override
    public boolean create(Book book) {
        return false;
    }

    public boolean create(BookCopies bookCopies) {
        return false;
    }

    @Override
    public boolean deleteById(String s) {
        return false;
    }

    @Override
    public Book getById(String s) {
        return null;
    }

    @Override
    public List<Book> getAll() {
        return List.of();
    }

    @Override
    public List<BookTM> getTableData() {
        try {

            ResultSet resultSet = CrudUtil.execute("SELECT b.title , b.isbn , b.author , b.category , b.publisher , COUNT(bc.copy_id) AS no_of_copies FROM book b LEFT JOIN book_copy bc ON b.isbn = bc.isbn GROUP BY b.isbn");

            ArrayList<BookTM> bookTMArrayList = new ArrayList<>();

            while(resultSet.next()){

                BookTM book = new BookTM(
                        resultSet.getString(1),
                        resultSet.getString(2),
                        resultSet.getString(3),
                        resultSet.getString(4),
                        resultSet.getString(5),
                        resultSet.getInt(6)
                );

                bookTMArrayList.add(book);
            }

            return bookTMArrayList;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getLastBookCopyId() {
        try {
            ResultSet resultSet = CrudUtil.execute("SELECT copy_id  FROM book_copy ORDER BY copy_id DESC LIMIT 1;");
            if(resultSet.next()){
                String lastId = resultSet.getString(1);
                return lastId;
            }

            return null;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean saveBookWithCopies(Book book, List<BookCopies> copiesList) {

        try {
            Connection connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);

            boolean isBookSaved = CrudUtil.execute("INSERT INTO book VALUES(?,?,?,?,?)",
                    book.getIsbn(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getCategory(),
                    book.getPublisher()
            );

            if (isBookSaved) {
                for (BookCopies copy : copiesList) {
                    boolean isCopySaved = CrudUtil.execute("INSERT INTO book_copy VALUES(?,?,?,?)",
                            copy.getCopyId(),
                            copy.getIsbn(),
                            copy.getCondition(),
                            copy.getAvailibility()
                    );
                    if (!isCopySaved) {
                        return false;
                    }
                }
                connection.commit();
                return true;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<BookUpdateTM> getUpdateTableData() {
        try {

            ResultSet resultSet = CrudUtil.execute("SELECT b.title , b.isbn , b.author , b.category , b.publisher , bc.copy_id , bc.condition_status , COUNT(bc.copy_id) OVER(PARTITION BY b.isbn) AS no_of_copies FROM book b LEFT JOIN book_copy bc ON b.isbn = bc.isbn");

            ArrayList<BookUpdateTM> updateBookTMArrayList = new ArrayList<>();

            while(resultSet.next()){

                BookUpdateTM book = new BookUpdateTM(
                        resultSet.getString(1),
                        resultSet.getString(2),
                        resultSet.getString(3),
                        resultSet.getString(4),
                        resultSet.getString(5),
                        resultSet.getString(6),
                        resultSet.getString(7),
                        resultSet.getInt(8)
                );

                updateBookTMArrayList.add(book);
            }

            return updateBookTMArrayList;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


}
