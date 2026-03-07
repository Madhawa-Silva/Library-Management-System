package repository.custom;

import model.Rental.Rental;
import model.TM.Book.RentalCart;
import repository.CrudRepository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface RentalRepository extends CrudRepository<Rental, String> {
    public String getLastRentalID() throws SQLException;
    int currentBorrowedCount(String id) throws SQLException;

    boolean updateCopies(RentalCart bookDetails, Connection connection) throws SQLException;
}
