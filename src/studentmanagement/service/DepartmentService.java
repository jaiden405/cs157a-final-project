package studentmanagement.service;
import studentmanagement.dao.DepartmentDAO;
import studentmanagement.model.Department;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class DepartmentService {
    private final DepartmentDAO departmentDAO;
    public DepartmentService() {
        this.departmentDAO = new DepartmentDAO();
    }

    public int addDepartment(String departmentName) throws SQLException {
        validateDepartmentName(departmentName);
        Department department = new Department(departmentName.trim());
        return departmentDAO.insertDepartment(department);
    }

    public List<Department> getAllDepartments() throws SQLException {
        return departmentDAO.getAllDepartments();
    }

    public Optional<Department> getDepartmentById(int departmentId) throws SQLException {
        if (departmentId <= 0) {
            throw new IllegalArgumentException("Invalid department ID.");
        }
        return departmentDAO.getDepartmentById(departmentId);
    }

    public boolean updateDepartment(int departmentId, String departmentName) throws SQLException {
        if (departmentId <= 0) {
            throw new IllegalArgumentException("Invalid department ID.");
        }
        validateDepartmentName(departmentName);
        Department department = new Department(departmentId, departmentName.trim());
        return departmentDAO.updateDepartment(department);
    }

    public boolean deleteDepartment(int departmentId) throws SQLException {
        if (departmentId <= 0) {
            throw new IllegalArgumentException("Invalid department ID.");
        }
        return departmentDAO.deleteDepartment(departmentId);
    }

    private void validateDepartmentName(String departmentName) {
        if (departmentName == null || departmentName.isBlank()) {
            throw new IllegalArgumentException("Department name is required.");
        }
        if (departmentName.trim().length() > 100) {
            throw new IllegalArgumentException("Department name cannot exceed 100 characters.");
        }
    }
}
