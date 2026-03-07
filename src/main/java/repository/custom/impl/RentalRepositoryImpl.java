package repository.custom.impl;

import model.Rental.Rental;
import model.TM.Book.RentalCart;
import repository.custom.RentalRepository;
import utill.CrudUtil;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class RentalRepositoryImpl implements RentalRepository {

    @Override
    public boolean create(Rental rental) throws SQLException {
        return false;
    }

    @Override
    public boolean create(Rental rental, Connection connection) throws SQLException {
        return CrudUtil.execute(
                connection,
                "INSERT INTO rental VALUES(?,?,?,?,?,?,?)",
                rental.getRentalId(),
                rental.getMemId(),
                rental.getBookCopyId(),
                rental.getIssueDate(),
                rental.getDueDate(),
                rental.getReturnDate(),
                rental.getRentalStatus()

        );
    }

    @Override
    public boolean update(Rental rental) throws SQLException {
        return false;
    }

    @Override
    public boolean deleteById(String s) throws SQLException {
        return false;
    }

    @Override
    public Rental getById(String s) throws SQLException {
        return null;
    }

    @Override
    public List<Rental> getAll() throws SQLException {
        return List.of();
    }

    public String getLastRentalID() throws SQLException {
        ResultSet resultSet = CrudUtil.execute("SELECT rental_id FROM rental ORDER BY rental_id DESC LIMIT 1;");
        if(resultSet.next()){
            String lastId = resultSet.getString(1);
            return lastId;
        }

        return null;
    }

    @Override
    public int currentBorrowedCount(String id) throws SQLException {
        int bookCount = 0;
        ResultSet resultSet = CrudUtil.execute("SELECT COUNT(*) FROM rental WHERE member_id = ? AND (rental_status = 'Active' OR rental_status = 'Overdue');" , id);

        if(resultSet.next()){
            bookCount=resultSet.getInt(1);
        }

        return bookCount;
    }

    @Override
    public boolean updateCopies(RentalCart bookDetail, Connection connection) throws SQLException {

        boolean updated = CrudUtil.execute(
                connection,
                "UPDATE book_copy SET availability_status   = ? WHERE copy_id = ?",
                "Borrowed ",
                bookDetail.getCopyId()
        );

        if(!updated) {
            return false;
        }

        return true;
    }


}
