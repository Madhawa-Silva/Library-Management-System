package utill;

import DB.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CrudUtil {

    public static <T>T execute(String sql , Object... args) throws SQLException {

        Connection connection = DBConnection.getInstance().getConnection();

        PreparedStatement psTm = connection.prepareStatement(sql);

        for(int i = 0 ; i < args.length ; i++){
            psTm.setObject((i+1) , args[i]);
        }

        if(sql.startsWith("SELECT") || sql.startsWith("select")){
            return (T) psTm.executeQuery();
        }

        return (T) (Boolean) (psTm.executeUpdate()>0);
    }

    public static <T> T execute(Connection connection, String sql, Object... args) throws SQLException {

        PreparedStatement psTm = connection.prepareStatement(sql);

        for (int i = 0 ; i < args.length ; i++) {
            psTm.setObject((i+1), args[i]);
        }

        if (sql.startsWith("SELECT") || sql.startsWith("select")) {
            return (T) psTm.executeQuery();
        }

        return (T) (Boolean) (psTm.executeUpdate() > 0);
    }
}
