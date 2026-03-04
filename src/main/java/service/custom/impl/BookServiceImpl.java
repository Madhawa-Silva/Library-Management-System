package service.custom.impl;

import DB.DBConnection;
import model.Books.BookDetail;
import model.Books.Book;
import model.Books.BookCopies;
import model.Member;
import model.TM.Book.BookTM;
import model.TM.Book.BookUpdateTM;
import repository.RepositoryFactory;
import repository.custom.BookRepository;
import service.custom.BookService;
import utill.RepositoryType;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookServiceImpl implements BookService {

    BookRepository bookRepository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.BOOK);


    @Override
    public boolean addBookAndCopies(Book book , int qty , String condition) throws SQLException {

        if (bookRepository.getById(book.getIsbn()) != null) {
            return false;
        }

        Connection connection = null;

        try {
            connection = DBConnection.getInstance().getConnection();

            connection.setAutoCommit(false);

            boolean isBookCreated = bookRepository.create(book,connection);
            if(!isBookCreated){
                connection.rollback();
                return false;
            }

            List<BookCopies> copiesList = new ArrayList<>();
            String currentId = generateBookCopyId();

            for (int i = 0; i < qty; i++) {

                copiesList.add(new BookCopies(currentId, book.getIsbn(), condition, "Available"));
                int id = Integer.parseInt(currentId.substring(3));
                currentId = String.format("BK-%04d", ++id);
            }

            boolean isCopiesCreated = bookRepository.createCopies(copiesList,connection);
            if(!isCopiesCreated){
                connection.rollback();
                return false;
            }

            connection.commit();
            return true;

        } catch (SQLException e) {
            try {
                if(connection != null)
                    connection.rollback();
            }
            catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
            return false;

        } finally {
            try {
                if (connection != null){
                    connection.setAutoCommit(true);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
    }


    }


    @Override
    public boolean deleteBook(String isbn) {
        return false;
    }

    @Override
    public Book searchBookById(String id) {
        return null;
    }

    @Override
    public List<Book> getAll() {
        return List.of();
    }

    @Override
    public List<BookTM> getAllTM() throws SQLException {
        return bookRepository.getTableData();
    }

    @Override
    public String generateBookCopyId() {
        String lastBookId = bookRepository.getLastBookCopyId();

        if(lastBookId == null || lastBookId.isEmpty()){
            return "BK-0001";
        }

        int id = Integer.parseInt(lastBookId.substring(3));
        id++;

        String newMemberId = String.format("BK-%04d",id);
        return  newMemberId;
    }

    @Override
    public List<BookUpdateTM> getAllBookDetailsTM() {
        return bookRepository.getAllBookDetails();
    }

    @Override
    public boolean updateBookAndCopies(Book book, List<BookUpdateTM> bookDetailList)  {
        Connection connection = null;
        try {
            connection = DBConnection.getInstance().getConnection();

            connection.setAutoCommit(false);

            boolean isBookUpdated = bookRepository.update(book,connection);
            if(!isBookUpdated){
                connection.rollback();
                return false;
            }

            boolean isCopiesUpdate = bookRepository.updateCopies(bookDetailList,connection);
            if(!isCopiesUpdate){
                connection.rollback();
                return false;
            }

            connection.commit();
            return true;

        } catch (SQLException e) {
            try {
                if(connection != null)
                    connection.rollback();
            }
            catch (SQLException ex) {
                ex.printStackTrace();
            }

            e.printStackTrace();
            return false;

        }finally {
            try {
                if (connection != null) {
                    connection.setAutoCommit(true);
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
         }
    }

    @Override
    public BookDetail getBookDetailsForIssue(String copyid) throws SQLException {
        return bookRepository.issueBookDetails(copyid);
    }

    @Override
    public List<String> getAllBookId() {
        List<BookUpdateTM> all = getAllBookDetailsTM();

        ArrayList<String> idList = new ArrayList<>();

        for(BookUpdateTM book: all){
            idList.add(book.getCopyId());

        }

        return idList;
    }


    public BookUpdateTM bookDetailsForIssue(String copyId){

        BookUpdateTM bookDetailsIssue = null;

        List<BookUpdateTM> allBookDetailsList = bookRepository.getAllBookDetails();

        for (BookUpdateTM book : allBookDetailsList){
            if(book.getCopyId().equals(copyId)){
                bookDetailsIssue = book;
                return bookDetailsIssue;
            }
        }
        return null;

    }


}
