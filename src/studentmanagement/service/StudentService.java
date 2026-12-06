package studentmanagement.service;
import studentmanagement.dao.StudentDAO;
import studentmanagement.model.Student;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService() {
        this.studentDAO = new StudentDAO();
    }

    public int registerStudent(String firstName, String lastName, String email, String phone) throws SQLException {
        validateStudent(firstName, lastName, email, phone);
        Student student = new Student(firstName.trim(), lastName.trim(), email.trim(), phone.trim());
        return studentDAO.insertStudent(student);
    }

    public List<Student> getAllStudents() throws SQLException {
        return studentDAO.getAllStudents();
    }

    public Optional<Student> getStudentById(int studentId) throws SQLException {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than zero.");
        }
        return studentDAO.getStudentById(studentId);
    }

    public boolean updateStudent(int studentId, String firstName, String lastName, String email, String phone) throws SQLException {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Invalid student ID.");
        }
        validateStudent(firstName, lastName, email, phone);
        Student student = new Student(studentId, firstName.trim(), lastName.trim(), email.trim(), phone.trim());
        return studentDAO.updateStudent(student);
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Invalid student ID.");
        }
        return studentDAO.deleteStudent(studentId);
    }

    private void validateStudent(String firstName, String lastName, String email, String phone) {
        if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank() || email == null || email.isBlank() || phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("All student fields are required.");
        }
        firstName = firstName.trim();
        lastName = lastName.trim();
        email = email.trim();
        phone = phone.trim();
        if (firstName.length() > 50 || lastName.length() > 50) {
            throw new IllegalArgumentException("Student names cannot exceed 50 characters.");
        }
        if (email.length() > 254 || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Please enter a valid email address.");
        }
        if (phone.length() > 20) {
            throw new IllegalArgumentException("Phone number cannot exceed 20 characters.");
        }
    }
}
