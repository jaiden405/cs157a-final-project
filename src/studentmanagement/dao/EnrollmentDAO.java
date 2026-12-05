package studentmanagement.dao;
import studentmanagement.config.DatabaseConnection;
import studentmanagement.model.Enrollment;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EnrollmentDAO {

	public int enrollStudent(Enrollment enrollment) throws SQLException {
        if (enrollment.getEnrollmentDate() == null) {
            throw new IllegalArgumentException("Enrollment date is required.");
        }
        String courseSql = "SELECT Capacity, IsOpen FROM Courses " + "WHERE CourseID = ? FOR UPDATE";
        String countSql = "SELECT COUNT(*) FROM Enrollments " + "WHERE CourseID = ? AND Term = ?";
        String insertSql = "INSERT INTO Enrollments " + "(StudentID, CourseID, Term, EnrollmentDate) " + "VALUES (?, ?, ?, ?)";
        try (
        	Connection connection = DatabaseConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                int capacity;
                boolean isOpen;
                try (PreparedStatement courseStatement = connection.prepareStatement(courseSql)) {
                    courseStatement.setInt(1, enrollment.getCourseId());
                    try (ResultSet courseResult = courseStatement.executeQuery()) {
                        if (!courseResult.next()) {
                        	throw new SQLException("The selected course does not exist.");
                        }
                        capacity = courseResult.getInt("Capacity");
                        isOpen = courseResult.getBoolean("IsOpen");
                    }
                }
                if (!isOpen) {
                    throw new SQLException("This course is not open for enrollment.");
                }
                int currentEnrollmentCount;
                try (
                	PreparedStatement countStatement =
                    connection.prepareStatement(countSql)) {
                    countStatement.setInt(1, enrollment.getCourseId());
                    countStatement.setString(2, enrollment.getTerm());
                    try (ResultSet countResult = countStatement.executeQuery()) {
                        countResult.next();
                        currentEnrollmentCount = countResult.getInt(1);
                    }
                }

                if (currentEnrollmentCount >= capacity) {
                    throw new SQLException("This course has reached capacity " + "for the selected term.");
                }
                int newEnrollmentId;
                try (PreparedStatement insertStatement = connection.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
                    insertStatement.setInt(1, enrollment.getStudentId());
                    insertStatement.setInt(2, enrollment.getCourseId());
                    insertStatement.setString(3, enrollment.getTerm());
                    insertStatement.setDate(4, Date.valueOf(enrollment.getEnrollmentDate()));
                    insertStatement.executeUpdate();
                    try (ResultSet keys = insertStatement.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException("Enrollment inserted, but no generated ID "+ "was returned.");
                        }

                        newEnrollmentId = keys.getInt(1);
                    }
                }
                connection.commit();
                return newEnrollmentId;
            } catch (SQLException | RuntimeException exception) {
                connection.rollback();
                throw exception;
            }
        }
    }

    public List<Enrollment> getAllEnrollments() throws SQLException {
        String sql = "SELECT EnrollmentID, StudentID, CourseID, " + "Term, EnrollmentDate FROM Enrollments " + "ORDER BY EnrollmentID";
        List<Enrollment> enrollments = new ArrayList<>();
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                enrollments.add(mapEnrollment(result));
            }
        }
        return enrollments;
    }

    public Optional<Enrollment> getEnrollmentById(int enrollmentId) throws SQLException {
        String sql = "SELECT EnrollmentID, StudentID, CourseID, " + "Term, EnrollmentDate FROM Enrollments " + "WHERE EnrollmentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, enrollmentId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapEnrollment(result));
                }
            }
        }
        return Optional.empty();
    }

    public List<Enrollment> getEnrollmentsByStudentId(int studentId) throws SQLException {
        String sql = "SELECT EnrollmentID, StudentID, CourseID, " + "Term, EnrollmentDate FROM Enrollments " + "WHERE StudentID = ? ORDER BY Term, CourseID";
        List<Enrollment> enrollments = new ArrayList<>();
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    enrollments.add(mapEnrollment(result));
                }
            }
        }
        return enrollments;
    }

    public List<Enrollment> getEnrollmentsByCourseId(int courseId, String term) throws SQLException {
        String sql = "SELECT EnrollmentID, StudentID, CourseID, " + "Term, EnrollmentDate FROM Enrollments " + "WHERE CourseID = ? AND Term = ? ORDER BY StudentID";
        List<Enrollment> enrollments = new ArrayList<>();
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, courseId);
            statement.setString(2, term);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    enrollments.add(mapEnrollment(result));
                }
            }
        }
        return enrollments;
    }

    public boolean updateEnrollmentDate(int enrollmentId, LocalDate enrollmentDate) throws SQLException {
        if (enrollmentDate == null) {
        	throw new IllegalArgumentException("Enrollment date is required.");
        }
        String sql = "UPDATE Enrollments SET EnrollmentDate = ? " + "WHERE EnrollmentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDate(1, Date.valueOf(enrollmentDate));
            statement.setInt(2, enrollmentId);
            return statement.executeUpdate() == 1;
        }
    }

    public boolean deleteEnrollment(int enrollmentId) throws SQLException {
        String sql = "DELETE FROM Enrollments WHERE EnrollmentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, enrollmentId);
            return statement.executeUpdate() == 1;
        }
    }

    private Enrollment mapEnrollment(ResultSet result) throws SQLException {
        Date sqlDate = result.getDate("EnrollmentDate");
        return new Enrollment(result.getInt("EnrollmentID"), result.getInt("StudentID"), result.getInt("CourseID"), result.getString("Term"), sqlDate.toLocalDate());
    }
}
