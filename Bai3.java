import java.sql.*;

public class Bai3 {

    private static final String URL = "jdbc:mysql://192.168.1.10:3306/Hospital_DB";
    private static final String USER = "admin";
    private static final String PASSWORD = "med123";

    public static void main(String[] args) {

        String inputId = "Bed_999";
        String sql = "UPDATE Beds SET bed_status = ? WHERE bed_id = ?";

        try (
                Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, "Occupied");
            ps.setString(2, inputId);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Cap nhat giuong benh thanh cong!");
            } else {
                System.out.println("Ma giuong khong ton tai!");
            }

        } catch (SQLException e) {
            System.out.println("Loi khi cap nhat du lieu!");
            e.printStackTrace();
        }
    }
}