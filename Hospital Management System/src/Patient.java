import java.sql.*;
import java.util.Scanner;

public class Patient {
    private Connection connection;
    private Scanner scanner;

    public Patient(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addPatient() {
        System.out.print("Enter Patient FirstName: ");
        String patientFirstName = scanner.next();
        System.out.print("Enter Patient LastName: ");
        String patientLastName = scanner.next();
        System.out.print("Enter Patient Gender: ");
        String patientGender = scanner.next();
        System.out.print("Enter Patient DOB (YYYY-MM-DD): ");
        String patientDOB = scanner.next();
        System.out.print("Enter Patient PhoneNumber: ");
        String patientPhoneNumber = scanner.next();
        System.out.print("Enter Patient Email: ");
        String patientEmail = scanner.next();

        try {
            String addPatientQuery = "INSERT INTO patients (FirstName, LastName, Gender, DateOfBirth, Phone, Email) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(addPatientQuery);
            preparedStatement.setString(1, patientFirstName);
            preparedStatement.setString(2, patientLastName);
            preparedStatement.setString(3, patientGender);
            preparedStatement.setString(4, patientDOB);
            preparedStatement.setString(5, patientPhoneNumber);
            preparedStatement.setString(6, patientEmail);

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("Patient Added Successfully");
            } else {
                System.out.println("Patient Add Failed");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewPatient() {
        String query = "SELECT * FROM patients";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("Patient Details:");
            System.out.println("+-----------+------------------------+---------------+---------+------------+---------------+------------------------+");
            System.out.println("| PatientID | First Name             | LastName      | Gender  | DOB        | Phone Number  | Email                  |");
            System.out.println("+-----------+------------------------+---------------+---------+------------+---------------+------------------------+");
            while (resultSet.next()) {
                String patientID = resultSet.getString("PatientID");
                String firstName = resultSet.getString("FirstName");
                String lastName = resultSet.getString("LastName");
                String gender = resultSet.getString("Gender");
                String dob = resultSet.getString("DateOfBirth");
                String phone = resultSet.getString("Phone");
                String email = resultSet.getString("Email");
                System.out.printf("|%-11s|%-24s|%-15s|%-8s|%-12s|%-15s|%-24s|\n",
                        patientID, firstName, lastName, gender, dob, phone, email);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getPatientById(int patientID) {
        String query = "SELECT FirstName, LastName, Gender, DateOfBirth, Phone, Email FROM patients WHERE PatientID = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, patientID);
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

