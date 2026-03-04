package repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface CrudRepository<T , ID> extends SuperRepository{

    boolean create(T t) throws SQLException;
    default boolean create (T t, Connection connection) throws SQLException {
        return create (t);
    }
    boolean update(T t) throws SQLException;
    default boolean update(T t, Connection connection) throws SQLException {
        return update(t);
    }
    boolean deleteById(ID id) throws SQLException;
    T getById(ID id) throws SQLException;
    List<T> getAll() throws SQLException;

}
