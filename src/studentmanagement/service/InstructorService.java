package studentmanagement.service;
import studentmanagement.dao.DepartmentDAO;
import studentmanagement.dao.InstructorDAO;
import studentmanagement.model.Department;
import studentmanagement.model.Instructor;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class InstructorService {

    private final InstructorDAO instructorDAO;
    private final DepartmentDAO departmentDAO;
    
    public InstructorService() {
        this.instructorDAO = new InstructorDAO();
        this.departmentDAO = new DepartmentDAO();
    }

    public int addInstructor(String firstName, String lastName, String email, int departmentId) throws SQLException {
        validateInstructor(firstName, lastName, email);
        validateDepartment(departmentId);
        Instructor instructor = new Instructor(firstName.trim(), lastName.trim(), email.trim(), departmentId);
        return instructorDAO.insertInstructor(instructor);
    }

    public List<Instructor> getAllInstructors() throws SQLException {
        return instructorDAO.getAllInstructors();
    }

    public List<Instructor> getInstructorsByDepartment(int departmentId) throws SQLException {
        validateDepartment(departmentId);
        return instructorDAO.getInstructorsByDepartment(departmentId);
    }

    public Optional<Instructor> getInstructorById(int instructorId) throws SQLException {
        if (instructorId <= 0) {
            throw new IllegalArgumentException("Invalid instructor ID.");
        }
        return instructorDAO.getInstructorById(instructorId);
    }

    public boolean updateInstructor(int instructorId,
String firstName, String lastName, String email, int departmentId) throws SQLException {
        if (instructorId <= 0) {
            throw new IllegalArgumentException("Invalid instructor ID.");
        }
        validateInstructor(firstName, lastName, email);
        validateDepartment(departmentId);
        Instructor instructor = new Instructor(instructorId, firstName.trim(), lastName.trim(), email.trim(), departmentId);
        return instructorDAO.updateInstructor(instructor);
    }

    public boolean deleteInstructor(int instructorId) throws SQLException {
        if (instructorId <= 0) {
            throw new IllegalArgumentException("Invalid instructor ID.");
        }
        return instructorDAO.deleteInstructor(instructorId);
    }

    private void validateInstructor(String firstName, String lastName, String email) {
        if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank() || email == null || email.isBlank()) {
            throw new IllegalArgumentException("All instructor fields are required.");
        }
        if (firstName.trim().length() > 50 || lastName.trim().length() > 50) {
            throw new IllegalArgumentException("Instructor names cannot exceed 50 characters.");
        }
        if (email.trim().length() > 254 || !email.trim().matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
    }

    private void validateDepartment(int departmentId) throws SQLException {
        if (departmentId <= 0) {
            throw new IllegalArgumentException("Invalid department ID.");
        }
        Optional<Department> department = departmentDAO.getDepartmentById(departmentId);
        if (department.isEmpty()) {
            throw new IllegalArgumentException("The selected department does not exist.");
        }
    }
}

