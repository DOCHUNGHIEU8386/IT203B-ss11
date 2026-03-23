import java.sql.*;
import java.util.ArrayList;
import java.util.List;

class Appointment {
    int id;
    String patientName;
    Date appointmentDate;
    String doctorName;
    String status;

    public Appointment(int id, String patientName, Date appointmentDate, String doctorName, String status) {
        this.id = id;
        this.patientName = patientName;
        this.appointmentDate = appointmentDate;
        this.doctorName = doctorName;
        this.status = status;
    }

    public Appointment(String patientName, Date appointmentDate, String doctorName, String status) {
        this.patientName = patientName;
        this.appointmentDate = appointmentDate;
        this.doctorName = doctorName;
        this.status = status;
    }
}

class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/MedicalAppointmentDB";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}

class AppointmentRepository {

    public void addAppointment(Appointment ap) {
        String sql = "INSERT INTO appointments(patient_name, appointment_date, doctor_name, status) VALUES (?, ?, ?, ?)";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, ap.patientName);
            ps.setDate(2, ap.appointmentDate);
            ps.setString(3, ap.doctorName);
            ps.setString(4, ap.status);

            ps.executeUpdate();
            System.out.println("Them lich kham thanh cong!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateAppointment(Appointment ap) {
        String sql = "UPDATE appointments SET patient_name=?, appointment_date=?, doctor_name=?, status=? WHERE id=?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setString(1, ap.patientName);
            ps.setDate(2, ap.appointmentDate);
            ps.setString(3, ap.doctorName);
            ps.setString(4, ap.status);
            ps.setInt(5, ap.id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Cap nhat thanh cong!");
            } else {
                System.out.println("Khong tim thay ID!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteAppointment(int id) {
        String sql = "DELETE FROM appointments WHERE id=?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                System.out.println("Xoa thanh cong!");
            } else {
                System.out.println("Khong tim thay ID!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Appointment getAppointmentById(int id) {
        String sql = "SELECT * FROM appointments WHERE id=?";

        try (
                Connection conn = DatabaseConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Appointment(
                        rs.getInt("id"),
                        rs.getString("patient_name"),
                        rs.getDate("appointment_date"),
                        rs.getString("doctor_name"),
                        rs.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Appointment> getAllAppointments() {
        List<Appointment> list = new ArrayList<>();
        String sql = "SELECT * FROM appointments";

        try (
                Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {
                list.add(new Appointment(
                        rs.getInt("id"),
                        rs.getString("patient_name"),
                        rs.getDate("appointment_date"),
                        rs.getString("doctor_name"),
                        rs.getString("status")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

public class btth {
    public static void main(String[] args) {

        AppointmentRepository repo = new AppointmentRepository();

        repo.addAppointment(new Appointment(
                "Nguyen Van A",
                Date.valueOf("2026-03-25"),
                "Dr. B",
                "Pending"
        ));

        repo.updateAppointment(new Appointment(
                1,
                "Nguyen Van A",
                Date.valueOf("2026-03-26"),
                "Dr. C",
                "Confirmed"
        ));

        Appointment ap = repo.getAppointmentById(1);
        if (ap != null) {
            System.out.println("Tim thay: " + ap.patientName);
        }

        List<Appointment> list = repo.getAllAppointments();
        for (Appointment a : list) {
            System.out.println(a.id + " | " + a.patientName + " | " + a.status);
        }

        repo.deleteAppointment(2);
    }
}