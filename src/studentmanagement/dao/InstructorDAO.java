package studentmanagement.dao;
import studentmanagement.config.DatabaseConnection;
import studentmanagement.model.Instructor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InstructorDAO {

    public int insertInstructor(Instructor instructor) throws SQLException {
        String sql = "INSERT INTO Instructors " + "(FirstName, LastName, Email, DepartmentID) " + "VALUES (?, ?, ?, ?)";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, instructor.getFirstName());
            statement.setString(2, instructor.getLastName());
            statement.setString(3, instructor.getEmail());
            statement.setInt(4, instructor.getDepartmentId());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        throw new SQLException("Instructor was inserted, but no generated ID was returned.");
    }

    public List<Instructor> getAllInstructors() throws SQLException {
        String sql = "SELECT InstructorID, FirstName, LastName, " + "Email, DepartmentID FROM Instructors " + "ORDER BY LastName, FirstName";
        List<Instructor> instructors = new ArrayList<>();
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                instructors.add(mapInstructor(result));
            }
        }
        return instructors;
    }

    public List<Instructor> getInstructorsByDepartment(int departmentId) throws SQLException {
        String sql = "SELECT InstructorID, FirstName, LastName, " + "Email, DepartmentID FROM Instructors " + "WHERE DepartmentID = ? ORDER BY LastName, FirstName";
        List<Instructor> instructors = new ArrayList<>();
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, departmentId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    instructors.add(mapInstructor(result));
                }
            }
        }
        return instructors;
    }

    public Optional<Instructor> getInstructorById(int instructorId) throws SQLException {
        String sql = "SELECT InstructorID, FirstName, LastName, " + "Email, DepartmentID FROM Instructors " + "WHERE InstructorID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, instructorId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapInstructor(result));
                }
            }
        }
        return Optional.empty();
    }

    public boolean updateInstructor(Instructor instructor) throws SQLException {
        String sql = "UPDATE Instructors SET FirstName = ?, LastName = ?, " + "Email = ?, DepartmentID = ? WHERE InstructorID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, instructor.getFirstName());
            statement.setString(2, instructor.getLastName());
            statement.setString(3, instructor.getEmail());
            statement.setInt(4, instructor.getDepartmentId());
            statement.setInt(5, instructor.getInstructorId());

            return statement.executeUpdate() == 1;
        }
    }

    public boolean deleteInstructor(int instructorId) throws SQLException {
        String sql = "DELETE FROM Instructors WHERE InstructorID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, instructorId);
            return statement.executeUpdate() == 1;
        }
    }
    private Instructor mapInstructor(ResultSet result) throws SQLException {
        return new Instructor(result.getInt("InstructorID"), result.getString("FirstName"), result.getString("LastName"), result.getString("Email"), result.getInt("DepartmentID"));
    }
}
