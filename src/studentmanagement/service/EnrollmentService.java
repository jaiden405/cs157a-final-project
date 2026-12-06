package studentmanagement.service;
import studentmanagement.dao.EnrollmentDAO;
import studentmanagement.dao.StudentDAO;
import studentmanagement.dao.CourseDAO;
import studentmanagement.model.Enrollment;
import studentmanagement.model.Student;
import studentmanagement.model.Course;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class EnrollmentService {

    private final EnrollmentDAO enrollmentDAO;
    private final StudentDAO studentDAO;
    private final CourseDAO courseDAO;

    public EnrollmentService() {
        this.enrollmentDAO = new EnrollmentDAO();
        this.studentDAO = new StudentDAO();
        this.courseDAO = new CourseDAO();
    }

    public int enrollStudent(int studentId, int courseId, String term, LocalDate enrollmentDate) throws SQLException {
        validateEnrollment(studentId, courseId, term, enrollmentDate);
        Optional<Student> student = studentDAO.getStudentById(studentId);
        if (student.isEmpty()) {
            throw new IllegalArgumentException("The selected student does not exist.");
        }
        Optional<Course> course = courseDAO.getCourseById(courseId);
        if (course.isEmpty()) {
            throw new IllegalArgumentException("The selected course does not exist.");
        }
        String normalizedTerm = term.trim();
        List<Enrollment> existingEnrollments = enrollmentDAO.getEnrollmentsByStudentId(studentId);
        for (Enrollment existing : existingEnrollments) {
            if (existing.getCourseId() == courseId && existing.getTerm().equalsIgnoreCase(normalizedTerm)) {
                throw new IllegalArgumentException("Student is already enrolled in this course " + "for the selected term.");
            }
        }
        Enrollment enrollment = new Enrollment(studentId, courseId, normalizedTerm, enrollmentDate);
        return enrollmentDAO.enrollStudent(enrollment);
    }

    public List<Enrollment> getAllEnrollments() throws SQLException {
        return enrollmentDAO.getAllEnrollments();
    }

    public Optional<Enrollment> getEnrollmentById(int enrollmentId) throws SQLException {
        if (enrollmentId <= 0) {
            throw new IllegalArgumentException("Invalid enrollment ID.");
        }
        return enrollmentDAO.getEnrollmentById(enrollmentId);
    }

    public List<Enrollment> getEnrollmentsByStudentId(int studentId) throws SQLException {
        validateStudentExists(studentId);
        return enrollmentDAO.getEnrollmentsByStudentId(studentId);
    }

    public List<Enrollment> getEnrollmentsByCourseId(int courseId, String term) throws SQLException {
        validateCourseExists(courseId);
        validateTerm(term);
        return enrollmentDAO.getEnrollmentsByCourseId(courseId, term.trim());
    }

    public boolean updateEnrollmentDate(int enrollmentId, LocalDate enrollmentDate) throws SQLException {
        if (enrollmentId <= 0) {
            throw new IllegalArgumentException("Invalid enrollment ID.");
        }
        if (enrollmentDate == null) {
            throw new IllegalArgumentException("Enrollment date is required.");
        }

        return enrollmentDAO.updateEnrollmentDate(enrollmentId, enrollmentDate);
    }

    public boolean deleteEnrollment(int enrollmentId) throws SQLException {
        if (enrollmentId <= 0) {
            throw new IllegalArgumentException("Invalid enrollment ID.");
        }
        return enrollmentDAO.deleteEnrollment(enrollmentId);
    }

    private void validateEnrollment(int studentId, int courseId, String term, LocalDate enrollmentDate) {
        if (studentId <= 0 || courseId <= 0) {
            throw new IllegalArgumentException("Valid student and course IDs are required.");
        }
        validateTerm(term);
        if (enrollmentDate == null) {
            throw new IllegalArgumentException("Enrollment date is required.");
        }
    }

    private void validateTerm(String term) {
        if (term == null || term.isBlank()) {
            throw new IllegalArgumentException("Academic term is required.");
        }
        if (term.trim().length() > 20) {
            throw new IllegalArgumentException("Academic term cannot exceed 20 characters.");
        }
    }

    private void validateStudentExists(int studentId) throws SQLException {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Invalid student ID.");
        }
        if (studentDAO.getStudentById(studentId).isEmpty()) {
            throw new IllegalArgumentException("The selected student does not exist.");
        }
    }

    private void validateCourseExists(int courseId) throws SQLException {
        if (courseId <= 0) {
            throw new IllegalArgumentException("Invalid course ID.");
        }
        if (courseDAO.getCourseById(courseId).isEmpty()) {
            throw new IllegalArgumentException("The selected course does not exist.");
        }
    }
}

