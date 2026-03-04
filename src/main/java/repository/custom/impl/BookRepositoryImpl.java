package repository.custom.impl;

import model.Books.BookDetail;
import model.Books.Book;
import model.Books.BookCopies;
import model.TM.Book.BookTM;
import model.TM.Book.BookUpdateTM;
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

    @Override
    public boolean create(Book book , Connection connection) throws SQLException {

        return CrudUtil.execute(connection,
                "INSERT INTO book VALUES(?,?,?,?,?)",
                book.getIsbn(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.getPublisher()
        );

    }

    @Override
    public boolean update(Book book) {
        return false;
    }

    @Override
    public boolean update(Book book ,Connection connection) throws SQLException {

        return CrudUtil.execute(connection,
                "UPDATE book SET  title = ? , author = ? , category = ? , publisher = ?   WHERE isbn = ?",
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.getPublisher(),
                book.getIsbn()
        );

    }

    public boolean create(BookCopies bookCopies) {
        return false;
    }

    @Override
    public boolean deleteById(String s) {
        return false;
    }

    @Override
    public Book getById(String isbn) throws SQLException {

        ResultSet resultSet = CrudUtil.execute("SELECT * FROM book WHERE isbn = ? ", isbn);

        if (!resultSet.next()) return null;

        Book book = new Book(
                resultSet.getString(1),
                resultSet.getString(2),
                resultSet.getString(3),
                resultSet.getString(4),
                resultSet.getString(5)
        );

        return book ;
    }

    @Override
    public List<Book> getAll() {
        return List.of();
    }

    @Override
    public List<BookTM> getTableData() throws SQLException {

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

    @Override
    public List<BookUpdateTM> getAllBookDetails() {
        try {

            ResultSet resultSet = CrudUtil.execute("SELECT b.title , b.isbn , b.author , b.category , b.publisher , bc.copy_id , bc.condition_status , COUNT(bc.copy_id) OVER(PARTITION BY b.isbn) AS no_of_copies , bc.availability_status FROM book b LEFT JOIN book_copy bc ON b.isbn = bc.isbn");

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
                        resultSet.getInt(8),
                        resultSet.getString(9)
                );

                updateBookTMArrayList.add(book);
            }

            return updateBookTMArrayList;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean updateCopies(List<BookUpdateTM> bookDetailList, Connection connection) throws SQLException {
        for(BookUpdateTM copy : bookDetailList){
            boolean updated = CrudUtil.execute(
                        connection,
                        "UPDATE book_copy SET condition_status  = ? WHERE copy_id = ?",
                        copy.getCondition(),
                        copy.getCopyId()
                );

            if(!updated) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean createCopies(List<BookCopies> copiesList, Connection connection) throws SQLException {

        for (BookCopies copy : copiesList) {
            boolean isCopySaved = CrudUtil.execute(connection,
                        "INSERT INTO book_copy VALUES(?,?,?,?)",
                        copy.getCopyId(),
                        copy.getIsbn(),
                        copy.getCondition(),
                        copy.getAvailibility()
                );

            if(!isCopySaved){
                return false;
            }
        }
        return true;
    }

    @Override
    public BookDetail issueBookDetails(String copyid) throws SQLException {

        ResultSet resultSet = CrudUtil.execute("SELECT b.title , b.isbn , b.author , b.category , b.publisher , bc.copy_id , bc.condition_status , bc.availability_status FROM book b LEFT JOIN book_copy bc ON b.isbn = bc.isbn WHERE bc.copy_id = ?" , copyid);

        if(resultSet.next()){
            return new BookDetail(
                    resultSet.getString(1),
                    resultSet.getString(2),
                    resultSet.getString(3),
                    resultSet.getString(4),
                    resultSet.getString(5),
                    resultSet.getString(6),
                    resultSet.getString(7),
                    resultSet.getString(8)
            );

        }
        return null;

    }

}
