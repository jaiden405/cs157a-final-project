package studentmanagement.dao;
import studentmanagement.config.DatabaseConnection;
import studentmanagement.model.Course;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CourseDAO {

    public int insertCourse(Course course) throws SQLException {
        String sql = "INSERT INTO Courses " + "(CourseCode, CourseName, Credits, DepartmentID, " + "InstructorID, Capacity, IsOpen) " + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setCourseParameters(statement, course);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        throw new SQLException("Course was inserted, but no generated ID was returned.");
    }

    public List<Course> getAllCourses() throws SQLException {
        String sql = "SELECT CourseID, CourseCode, CourseName, " + "Credits, DepartmentID, InstructorID, Capacity, IsOpen " + "FROM Courses ORDER BY CourseCode";
        List<Course> courses = new ArrayList<>();
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                courses.add(mapCourse(result));
            }
        }
        return courses;
    }

    public List<Course> getOpenCourses() throws SQLException {
        String sql = "SELECT CourseID, CourseCode, CourseName, " + "Credits, DepartmentID, InstructorID, Capacity, IsOpen " + "FROM Courses WHERE IsOpen = TRUE ORDER BY CourseCode";
        List<Course> courses = new ArrayList<>();
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                courses.add(mapCourse(result));
            }
        }
        return courses;
    }

    public Optional<Course> getCourseById(int courseId) throws SQLException {
        String sql = "SELECT CourseID, CourseCode, CourseName, " + "Credits, DepartmentID, InstructorID, Capacity, IsOpen " + "FROM Courses WHERE CourseID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, courseId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapCourse(result));
                }
            }
        }
        return Optional.empty();
    }

    public boolean updateCourse(Course course) throws SQLException {
        String sql = "UPDATE Courses SET CourseCode = ?, CourseName = ?, " + "Credits = ?, DepartmentID = ?, InstructorID = ?, " + "Capacity = ?, IsOpen = ? WHERE CourseID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            setCourseParameters(statement, course);
            statement.setInt(8, course.getCourseId());
            return statement.executeUpdate() == 1;
        }
    }

    public boolean deleteCourse(int courseId) throws SQLException {
        String sql = "DELETE FROM Courses WHERE CourseID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, courseId);
            return statement.executeUpdate() == 1;
        }
    }

    private void setCourseParameters(PreparedStatement statement, Course course) throws SQLException {
        statement.setString(1, course.getCourseCode());
        statement.setString(2, course.getCourseName());
        statement.setInt(3, course.getCredits());
        statement.setInt(4, course.getDepartmentId());
        statement.setInt(5, course.getInstructorId());
        statement.setInt(6, course.getCapacity());
        statement.setBoolean(7, course.isOpen());
    }

    private Course mapCourse(ResultSet result) throws SQLException {
        return new Course(result.getInt("CourseID"), result.getString("CourseCode"), result.getString("CourseName"), result.getInt("Credits"), result.getInt("DepartmentID"), result.getInt("InstructorID"), result.getInt("Capacity"), result.getBoolean("IsOpen"));
    }
}

