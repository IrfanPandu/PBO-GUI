package backend;

import java.sql.*;

public class connect {
    private static Connection connection;

    public static void connectDB() {
        if (connection == null) {
            try {
                String url = "jdbc:postgresql://localhost:5432/dbperpus";
                String user = "postgres";
                String password = "1";

                DriverManager.registerDriver(new org.postgresql.Driver());
                connection = DriverManager.getConnection(url, user, password);
                System.out.println("Koneksi Berhasil");
            } catch (SQLException e) {
                System.out.println("Koneksi Gagal: " + e.getMessage());
            }
        }
    }

    public static int insertQueryGetId(String query) {
        connectDB();
        int result = -1;

        try {
            Statement statement = connection.createStatement();
            statement.executeUpdate(query, Statement.RETURN_GENERATED_KEYS);

            ResultSet rs = statement.getGeneratedKeys();
            if (rs.next()) {
                result = rs.getInt(1);
            }
            rs.close();
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    public static boolean executeQuery(String query) {
        connectDB();
        boolean result = false;

        try {
            Statement statement = connection.createStatement();
            statement.executeUpdate(query);
            result = true;
            statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    public static ResultSet selectQuery(String query) {
        connectDB();
        ResultSet resultSet = null;

        try {
            Statement statement = connection.createStatement(
                ResultSet.TYPE_FORWARD_ONLY,
                ResultSet.CONCUR_READ_ONLY
            );

            resultSet = statement.executeQuery(query);
            statement.closeOnCompletion();

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultSet;
    }
}
