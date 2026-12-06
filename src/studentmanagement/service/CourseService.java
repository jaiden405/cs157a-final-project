package studentmanagement.service;
import studentmanagement.dao.CourseDAO;
import studentmanagement.dao.DepartmentDAO;
import studentmanagement.dao.InstructorDAO;
import studentmanagement.model.Course;
import studentmanagement.model.Department;
import studentmanagement.model.Instructor;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CourseService {
    private final CourseDAO courseDAO;
    private final DepartmentDAO departmentDAO;
    private final InstructorDAO instructorDAO;

    public CourseService() {
        this.courseDAO = new CourseDAO();
        this.departmentDAO = new DepartmentDAO();
        this.instructorDAO = new InstructorDAO();
    }

    public int addCourse(Course course) throws SQLException {
        validateCourse(course);
        validateReferences(course.getDepartmentId(),course.getInstructorId());
        Course newCourse = new Course(course.getCourseCode().trim(), course.getCourseName().trim(), course.getCredits(), course.getDepartmentId(), course.getInstructorId(), course.getCapacity(), course.isOpen());
        return courseDAO.insertCourse(newCourse);
    }

    public List<Course> getAllCourses() throws SQLException {
        return courseDAO.getAllCourses();
    }

    public List<Course> getOpenCourses() throws SQLException {
        return courseDAO.getOpenCourses();
    }

    public Optional<Course> getCourseById(int courseId) throws SQLException {
        if (courseId <= 0) {
            throw new IllegalArgumentException("Invalid course ID.");
        }
        return courseDAO.getCourseById(courseId);
    }

    public boolean updateCourse(Course course) throws SQLException {
        if (course.getCourseId() <= 0) {
            throw new IllegalArgumentException("Invalid course ID.");
        }
        validateCourse(course);
        validateReferences(course.getDepartmentId(),course.getInstructorId());
        Course updatedCourse = new Course(course.getCourseId(), course.getCourseCode().trim(), course.getCourseName().trim(), course.getCredits(), course.getDepartmentId(), course.getInstructorId(), course.getCapacity(), course.isOpen());
        return courseDAO.updateCourse(updatedCourse);
    }

    public boolean deleteCourse(int courseId) throws SQLException {
        if (courseId <= 0) {
            throw new IllegalArgumentException("Invalid course ID.");
        }
        return courseDAO.deleteCourse(courseId);
    }

    private void validateCourse(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course information is required.");
        }
        if (course.getCourseCode() == null || course.getCourseCode().isBlank() || course.getCourseName() == null || course.getCourseName().isBlank()) {
            throw new IllegalArgumentException("Course code and course name are required.");
        }
        if (course.getCourseCode().trim().length() > 20) {
            throw new IllegalArgumentException("Course code cannot exceed 20 characters.");
        }
        if (course.getCourseName().trim().length() > 100) {
            throw new IllegalArgumentException("Course name cannot exceed 100 characters.");
        }
        if (course.getCredits() <= 0) {
            throw new IllegalArgumentException("Course credits must be greater than zero.");
        }
        if (course.getCapacity() <= 0) {
            throw new IllegalArgumentException("Course capacity must be greater than zero.");
        }
    }

    private void validateReferences(int departmentId, int instructorId) throws SQLException {
        if (departmentId <= 0 || instructorId <= 0) {
            throw new IllegalArgumentException("A valid department and instructor are required.");
        }
        Optional<Department> department = departmentDAO.getDepartmentById(departmentId);
        Optional<Instructor> instructor = instructorDAO.getInstructorById(instructorId);
        if (department.isEmpty()) {
            throw new IllegalArgumentException("The selected department does not exist.");
        }
        if (instructor.isEmpty()) {
            throw new IllegalArgumentException("The selected instructor does not exist.");
        }
    }
}
