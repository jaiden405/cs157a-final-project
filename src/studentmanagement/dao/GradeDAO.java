package studentmanagement.dao;
import studentmanagement.config.DatabaseConnection;
import studentmanagement.model.Grade;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GradeDAO {

	public int insertGrade(Grade grade) throws SQLException {
        validatePercentage(grade.getPercentage());
        String sql = "INSERT INTO Grades " + "(EnrollmentID, Percentage) VALUES (?, ?)";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, grade.getEnrollmentId());
            statement.setBigDecimal(2, grade.getPercentage());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        throw new SQLException("Grade was inserted, but no generated ID was returned.");
    }

    public List<Grade> getAllGrades() throws SQLException {
        String sql = "SELECT GradeID, EnrollmentID, " + "Percentage, LastUpdated FROM Grades " + "ORDER BY GradeID";
        List<Grade> grades = new ArrayList<>();
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                grades.add(mapGrade(result));
            }
        }
        return grades;
    }

    public Optional<Grade> getGradeById(int gradeId) throws SQLException {
        String sql = "SELECT GradeID, EnrollmentID, " + "Percentage, LastUpdated FROM Grades " + "WHERE GradeID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gradeId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapGrade(result));
                }
            }
        }
        return Optional.empty();
    }

    public Optional<Grade> getGradeByEnrollmentId(int enrollmentId) throws SQLException {
        String sql = "SELECT GradeID, EnrollmentID, " + "Percentage, LastUpdated FROM Grades " + "WHERE EnrollmentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, enrollmentId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapGrade(result));
                }
            }
        }
        return Optional.empty();
    }

    public boolean updateGrade(Grade grade) throws SQLException {
        validatePercentage(grade.getPercentage());
        String sql = "UPDATE Grades SET Percentage = ? " + "WHERE GradeID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBigDecimal(1, grade.getPercentage());
            statement.setInt(2, grade.getGradeId());
            return statement.executeUpdate() == 1;
        }
    }

    public boolean updateGradeByEnrollmentId(int enrollmentId, BigDecimal percentage) throws SQLException {
        validatePercentage(percentage);
        String sql = "UPDATE Grades SET Percentage = ? " + "WHERE EnrollmentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBigDecimal(1, percentage);
            statement.setInt(2, enrollmentId);
            return statement.executeUpdate() == 1;
        }
    }

    public boolean deleteGrade(int gradeId) throws SQLException {
        String sql = "DELETE FROM Grades WHERE GradeID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, gradeId);
            return statement.executeUpdate() == 1;
        }
    }

    private void validatePercentage(BigDecimal percentage) {
        if (percentage == null || percentage.compareTo(BigDecimal.ZERO) < 0 || percentage.compareTo(new BigDecimal("100.00")) > 0) {
            throw new IllegalArgumentException("Percentage must be between 0 and 100.");
        }
    }
    private Grade mapGrade(ResultSet result) throws SQLException {
        Timestamp timestamp = result.getTimestamp("LastUpdated");
        return new Grade(result.getInt("GradeID"), result.getInt("EnrollmentID"), result.getBigDecimal("Percentage"), timestamp.toLocalDateTime());
    }
}
