import java.sql.*;

public class Bai2 {

    private static final String URL = "jdbc:mysql://192.168.1.10:3306/Hospital_DB";
    private static final String USER = "admin";
    private static final String PASSWORD = "med123";

    public static void main(String[] args) {

        String sql = "SELECT medicine_name, stock FROM Pharmacy";

        try (
                Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {
                System.out.println(
                        "Thuoc: " + rs.getString("medicine_name") +
                                " | So luong: " + rs.getInt("stock")
                );
            }

        } catch (SQLException e) {
            System.out.println("Loi ket noi CSDL!");
            e.printStackTrace();
        }
    }
}