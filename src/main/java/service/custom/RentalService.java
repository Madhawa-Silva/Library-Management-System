package service.custom;

import model.Member;
import model.Rental.Rental;
import model.TM.Book.RentalCart;
import service.SuperService;

import java.sql.SQLException;
import java.util.List;

public interface RentalService extends SuperService {
    boolean addRentalandUpdateCopies(List<Rental> rentalList , List<RentalCart> bookDetailList);
    boolean deleteRental(String id) throws SQLException;
    Member searchRentalById(String id) throws SQLException;
    List<Rental> getAll() throws SQLException;
    String generateRentalId() throws SQLException;
    boolean update(Rental updateRental) throws SQLException;
    int canBuyBookCount(String id , String memType) throws SQLException;

}
