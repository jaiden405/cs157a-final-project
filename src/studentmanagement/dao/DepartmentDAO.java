package studentmanagement.dao;
import studentmanagement.config.DatabaseConnection;
import studentmanagement.model.Department;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DepartmentDAO {

    public int insertDepartment(Department department) throws SQLException {
        String sql = "INSERT INTO Departments " + "(DepartmentName) VALUES (?)";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, department.getDepartmentName());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        throw new SQLException("Department was inserted, but no generated ID was returned.");
    }

    public List<Department> getAllDepartments() throws SQLException {
        String sql = "SELECT DepartmentID, DepartmentName " + "FROM Departments ORDER BY DepartmentName";
        List<Department> departments = new ArrayList<>();
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                departments.add(mapDepartment(result));
            }
        }
        return departments;
    }

    public Optional<Department> getDepartmentById(int departmentId) throws SQLException {
        String sql = "SELECT DepartmentID, DepartmentName " + "FROM Departments WHERE DepartmentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, departmentId);
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    return Optional.of(mapDepartment(result));
                }
            }
        }
        return Optional.empty();
    }

    public boolean updateDepartment(Department department) throws SQLException {
        String sql = "UPDATE Departments SET DepartmentName = ? " + "WHERE DepartmentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, department.getDepartmentName());
            statement.setInt(2, department.getDepartmentId());
            return statement.executeUpdate() == 1;
        }
    }

    public boolean deleteDepartment(int departmentId) throws SQLException {
        String sql = "DELETE FROM Departments WHERE DepartmentID = ?";
        try (
        	Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, departmentId);
            return statement.executeUpdate() == 1;
        }
    }

    private Department mapDepartment(ResultSet result) throws SQLException {
        return new Department(result.getInt("DepartmentID"), result.getString("DepartmentName"));
    }
}
