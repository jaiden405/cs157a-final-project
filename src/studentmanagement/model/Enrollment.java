package studentmanagement.model;
import java.time.LocalDate;

public class Enrollment {

    private int enrollmentId;
    private int studentId;
    private int courseId;
    private String term;
    private LocalDate enrollmentDate;

    public Enrollment() {
    	
    }

    public Enrollment(int studentId, int courseId, String term, LocalDate enrollmentDate) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.term = term;
        this.enrollmentDate = enrollmentDate;
    }

    public Enrollment(int enrollmentId, int studentId, int courseId, String term, LocalDate enrollmentDate) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.courseId = courseId;
        this.term = term;
        this.enrollmentDate = enrollmentDate;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getTerm() {
        return term;
    }

    public void setTerm(String term) {
        this.term = term;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    public void setEnrollmentDate(LocalDate enrollmentDate) {
        this.enrollmentDate = enrollmentDate;
    }

    @Override
    public String toString() {
        return "Enrollment #" + enrollmentId + " | Student #" + studentId + " | Course #" + courseId + " | " + term;
    }
}
