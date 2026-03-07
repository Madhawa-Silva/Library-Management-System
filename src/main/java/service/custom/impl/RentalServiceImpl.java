package service.custom.impl;

import DB.DBConnection;
import model.Member;
import model.Rental.Rental;
import model.TM.Book.RentalCart;
import repository.RepositoryFactory;
import repository.custom.RentalRepository;
import service.custom.RentalService;
import utill.RepositoryType;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class RentalServiceImpl implements RentalService {

    RentalRepository rentalRepository = RepositoryFactory.getInstance().getRepositoryType(RepositoryType.RENTAL);


    @Override
    public boolean addRentalandUpdateCopies(List<Rental> rentalList , List<RentalCart> bookDetailList)  {
        Connection connection = null;

        try{
            connection = DBConnection.getInstance().getConnection();

            connection.setAutoCommit(false);


            for (Rental rental : rentalList){
                boolean isRentalAdd = rentalRepository.create(rental , connection);
                if(!isRentalAdd){
                    connection.rollback();
                    return false;
                }
            }

            for (RentalCart cartItem : bookDetailList){
                boolean isCopyUpdate = rentalRepository.updateCopies(cartItem , connection);
                if(!isCopyUpdate){
                    connection.rollback();
                    return false;
                }
            }

            connection.commit();
            return true;


        }catch (SQLException e){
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
    public boolean deleteRental(String id) throws SQLException {
        return false;
    }

    @Override
    public Member searchRentalById(String id) throws SQLException {
        return null;
    }

    @Override
    public List<Rental> getAll() throws SQLException {
        return List.of();
    }

    @Override
    public String generateRentalId()  {
        String lastId = null;
        try {
            lastId = rentalRepository.getLastRentalID();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        if(lastId == null || lastId.isEmpty()){
            return "R00001";
        }

        int id = Integer.parseInt(lastId.substring(1));
        id++;

        String newMemberId = String.format("R%05d",id);
        return  newMemberId;

    }

    @Override
    public boolean update(Rental updateRental) throws SQLException {
        return false;
    }

    @Override
    public int canBuyBookCount(String id , String memType) throws SQLException {
        int borrowedBookCount = rentalRepository.currentBorrowedCount(id);

        int canBuyCount = 0;

        String membershipType = memType;
        switch (memType) {
            case "Premium":
                canBuyCount = 5;
                break;
            case "Standard":
                canBuyCount = 2;
                break;
            case "Teacher":
                canBuyCount = 4;
                break;
            case "Student":
                canBuyCount = 3;
                break;
            default:
                canBuyCount = 0;
        }

        return canBuyCount - borrowedBookCount;
    }
}
