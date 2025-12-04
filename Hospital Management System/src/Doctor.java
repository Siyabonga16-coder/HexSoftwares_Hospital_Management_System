import java.sql.*;
import java.util.Scanner;
import java.io.*;
public class Doctor {
    private Connection connnection;
    private Scanner scanner;


    public Doctor(Connection connnection, Scanner scanner) {
        this.connnection = connnection;
        this.scanner = scanner;
    }
    public void addDoctor() {
        System.out.println("Enter Doctor FirstName: ");
        String doctorFirstName = scanner.next();
        System.out.print("Enter Doctor LastName: ");
        String doctorLastName = scanner.next();
        System.out.print("Enter Doctor Specialty: ");
        String doctorSpecialty = scanner.next();
        System.out.print("Enter Doctor PhoneNumber: ");
        String doctorPhoneNumber = scanner.next();
        System.out.print("Enter Doctor Email: ");
        String doctorEmail = scanner.next();

        try {
            String addDoctorQuery = "INSERT INTO Doctor (FirstName, LastName, Specialty, Phone, Email) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connnection.prepareStatement(addDoctorQuery);

            preparedStatement.setString(1, doctorFirstName);
            preparedStatement.setString(2, doctorLastName);
            preparedStatement.setString(3, doctorSpecialty);
            preparedStatement.setString(4, doctorPhoneNumber);
            preparedStatement.setString(5, doctorEmail);

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows > 0) {
                System.out.println("✅ Doctor Added Successfully");
            } else {
                System.out.println("⚠️ Doctor Add Failed");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewDoctor() {
        String query = "SELECT * FROM Doctor";
        try {
            PreparedStatement preparedStatement = connnection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            System.out.println("Doctor Details:");
            System.out.println("+------------+----------------------+----------------------+----------------------+-------------------+---------------------------+");
            System.out.println("| DoctorID   | First Name           | Last Name            | Specialty            | Phone Number      | Email                     |");
            System.out.println("+------------+----------------------+----------------------+----------------------+-------------------+---------------------------+");

            while (resultSet.next()) {
                String doctorID = resultSet.getString("DoctorID");
                String firstName = resultSet.getString("FirstName");
                String lastName = resultSet.getString("LastName");
                String specialty = resultSet.getString("Specialty");
                String phone = resultSet.getString("Phone");
                String email = resultSet.getString("Email");

                System.out.printf("|%-12s|%-22s|%-22s|%-22s|%-19s|%-27s|\n",
                        doctorID, firstName, lastName, specialty, phone, email);
            }

            System.out.println("+------------+----------------------+----------------------+----------------------+-------------------+---------------------------+");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getDoctorById(int doctorID) {
        String query = "SELECT FirstName, LastName, Specialty, Phone, Email FROM Doctor WHERE DoctorID = ?";
        try {
            PreparedStatement preparedStatement = connnection.prepareStatement(query);
            preparedStatement.setInt(1, doctorID);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                String firstName = resultSet.getString("FirstName");
                String lastName = resultSet.getString("LastName");
                String specialty = resultSet.getString("Specialty");
                String phone = resultSet.getString("Phone");
                String email = resultSet.getString("Email");

                System.out.printf("|%-12s|%-20s|%-20s|%-15s|%-25s|\n",
                        firstName, lastName, specialty, phone, email);
                return true;
            } else {
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }


}
