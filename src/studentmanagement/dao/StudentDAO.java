package studentmanagement.dao;
import studentmanagement.config.DatabaseConnection;
import studentmanagement.model.Student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StudentDAO {

    public int insertStudent(Student student) throws SQLException {
        String sql = "INSERT INTO Students " + "(FirstName, LastName, Email, Phone) " + "VALUES (?, ?, ?, ?)";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, student.getFirstName());
            statement.setString(2, student.getLastName());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getPhone());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        throw new SQLException("Student was inserted, but no generated ID was returned.");
    }

    public List<Student> getAllStudents() throws SQLException {
        String sql = "SELECT StudentID, FirstName, LastName, Email, Phone " + "FROM Students ORDER BY StudentID";
        List<Student> students = new ArrayList<>();
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                students.add(mapStudent(result));
            }
        }
        return students;
    }

    public Optional<Student> getStudentById(int studentId) throws SQLException {
        String sql = "SELECT StudentID, FirstName, LastName, Email, Phone " + "FROM Students WHERE StudentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapStudent(result));
                }
            }
        }
        return Optional.empty();
    }

    public boolean updateStudent(Student student) throws SQLException {
        String sql = "UPDATE Students SET FirstName = ?, LastName = ?, " + "Email = ?, Phone = ? WHERE StudentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, student.getFirstName());
            statement.setString(2, student.getLastName());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getPhone());
            statement.setInt(5, student.getStudentId());
            return statement.executeUpdate() == 1;
        }
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM Students WHERE StudentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
        	PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            return statement.executeUpdate() == 1;
        }
    }

    private Student mapStudent(ResultSet result) throws SQLException {
        return new Student(result.getInt("StudentID"), result.getString("FirstName"), result.getString("LastName"), result.getString("Email"), result.getString("Phone"));
    }
}
