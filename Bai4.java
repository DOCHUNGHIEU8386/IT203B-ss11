import java.sql.*;

public class Bai4 {

    private static final String URL = "jdbc:mysql://localhost:3306/Hospital_DB";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    public static void main(String[] args) {

        String patientName = "' OR '1'='1";

        patientName = patientName.replace("'", "")
                .replace("--", "")
                .replace(";", "");

        String sql = "SELECT * FROM Patients WHERE full_name = '" + patientName + "'";

        try (
                Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {
                System.out.println(rs.getString("full_name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}