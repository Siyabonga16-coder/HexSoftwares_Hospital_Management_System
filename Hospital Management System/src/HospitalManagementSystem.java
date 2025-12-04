import java.sql.*;
import java.util.Scanner;

public class HospitalManagementSystem {
    private static final String url = "jdbc:mysql://localhost:3306/hospital";
    private static final String username = "root";
    private static final String password = "MnguniNhla@2005";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        Scanner input = new Scanner(System.in);

        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            Patient patient = new Patient(conn, input);
            Doctor doctor = new Doctor(conn, input);

            while (true) {
                System.out.println("Hospital Management System");
                System.out.println("1. Add Doctor");
                System.out.println("2. Add Patient");
                System.out.println("3. View Doctor");
                System.out.println("4. View Patient");
                System.out.println("5. Make Appointment");
                System.out.println("6. Exit");
                System.out.println("Enter your choice");
                int choice = input.nextInt();

                switch (choice) {
                    case 1:
                        doctor.addDoctor();
                        break;
                    case 2:
                        patient.addPatient();
                        break;
                    case 3:
                        doctor.viewDoctor();
                        break;
                    case 4:
                        patient.viewPatient();
                        break;
                    case 5:
                        makeAppointment(doctor, patient, conn);
                        System.out.println();
                        break;
                    case 6:
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid choice");
                        break;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void makeAppointment(Doctor doctor, Patient patient, Connection conn) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Patient ID");
        int patientId = input.nextInt();
        System.out.println("Enter Doctor ID");
        int doctorId = input.nextInt();
        input.nextLine();
        System.out.println("Enter the Reason");
        String reason = input.nextLine();
        System.out.println("Enter appointment Date (YYYY-MM-DD Hour:Minute:Second)");
        String appointmentDate = input.nextLine();

        if (patient.getPatientById(patientId) && doctor.getDoctorById(doctorId)) {
            if (checkDoctorAvailability(doctorId, appointmentDate, conn)) {
                String appointQuery = "INSERT INTO Appointment (PatientID, DoctorID, AppointmentDate, Reason) VALUES (?,?,?,?)";
                try {
                    PreparedStatement preparedStatement = conn.prepareStatement(appointQuery);
                    preparedStatement.setInt(1, patientId);
                    preparedStatement.setInt(2, doctorId);
                    preparedStatement.setString(3, appointmentDate);
                    preparedStatement.setString(4, reason);

                    if (preparedStatement.executeUpdate() > 0) {
                        System.out.println("\n📋 Appointment Confirmation Report");
                        System.out.println("----------------------------------------");
                        System.out.println("Patient ID       : " + patientId);
                        System.out.println("Doctor ID        : " + doctorId);
                        System.out.println("Appointment Date : " + appointmentDate);
                        System.out.println("Reason           : " + reason);
                        System.out.println("----------------------------------------");
                        System.out.println("✅ Appointment successfully scheduled.\n");
                    } else {
                        System.out.println("Appointment Not Added");
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Doctor is not available on this date");
            }
        } else {
            System.out.println("Patient ID and Doctor ID do not match");
        }
    }

    public static boolean checkDoctorAvailability(int doctorId, String appointmentDate, Connection conn) {
        String query = "SELECT COUNT(*) FROM Appointment WHERE DoctorID = ? AND AppointmentDate = ?";
        try {
            PreparedStatement preparedStatement = conn.prepareStatement(query);
            preparedStatement.setInt(1, doctorId);
            preparedStatement.setString(2, appointmentDate);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                int count = resultSet.getInt(1);
                return count == 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static boolean validateDate(String date) {
        return date.length() == 19;
    }
}

