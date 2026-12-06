package studentmanagement.service;
import studentmanagement.dao.EnrollmentDAO;
import studentmanagement.dao.GradeDAO;
import studentmanagement.model.Enrollment;
import studentmanagement.model.Grade;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class GradeService {

    private final GradeDAO gradeDAO;
    private final EnrollmentDAO enrollmentDAO;

    public GradeService() {
        this.gradeDAO = new GradeDAO();
        this.enrollmentDAO = new EnrollmentDAO();
    }

    public int recordGrade(int enrollmentId, BigDecimal percentage) throws SQLException {
        if (enrollmentId <= 0) {
            throw new IllegalArgumentException("Invalid enrollment ID.");
        }
        BigDecimal validatedPercentage = validatePercentage(percentage);
        Optional<Enrollment> enrollment = enrollmentDAO.getEnrollmentById(enrollmentId);
        if (enrollment.isEmpty()) {
            throw new IllegalArgumentException("The selected enrollment does not exist.");
        }
        Optional<Grade> existingGrade = gradeDAO.getGradeByEnrollmentId(enrollmentId);
        if (existingGrade.isPresent()) {
            throw new IllegalArgumentException("A grade has already been recorded " + "for this enrollment.");
        }
        Grade grade = new Grade(enrollmentId, validatedPercentage);
        return gradeDAO.insertGrade(grade);
    }

    public List<Grade> getAllGrades() throws SQLException {
        return gradeDAO.getAllGrades();
    }

    public Optional<Grade> getGradeById(int gradeId) throws SQLException {
        if (gradeId <= 0) {
            throw new IllegalArgumentException("Invalid grade ID.");
        }
        return gradeDAO.getGradeById(gradeId);
    }

    public Optional<Grade> getGradeByEnrollmentId(int enrollmentId) throws SQLException {
        if (enrollmentId <= 0) {
            throw new IllegalArgumentException("Invalid enrollment ID.");
        }
        return gradeDAO.getGradeByEnrollmentId(enrollmentId);
    }

    public boolean updateGrade(int gradeId, BigDecimal percentage) throws SQLException {
        if (gradeId <= 0) {
            throw new IllegalArgumentException("Invalid grade ID.");
        }
        BigDecimal validatedPercentage = validatePercentage(percentage);
        Grade grade = gradeDAO.getGradeById(gradeId).orElseThrow(() -> new IllegalArgumentException("The selected grade does not exist."));
        grade.setPercentage(validatedPercentage);
        return gradeDAO.updateGrade(grade);
    }

    public boolean updateGradeByEnrollmentId(int enrollmentId, BigDecimal percentage) throws SQLException {
        if (enrollmentId <= 0) {
            throw new IllegalArgumentException("Invalid enrollment ID.");
        }     
        BigDecimal validatedPercentage = validatePercentage(percentage);
        if (enrollmentDAO.getEnrollmentById(enrollmentId).isEmpty()) {
            throw new IllegalArgumentException("The selected enrollment does not exist.");
        }
        if (gradeDAO.getGradeByEnrollmentId(enrollmentId).isEmpty()) {
            throw new IllegalArgumentException("No grade exists for this enrollment.");
        }
        return gradeDAO.updateGradeByEnrollmentId(enrollmentId,validatedPercentage);
    }

    public boolean deleteGrade(int gradeId) throws SQLException {
        if (gradeId <= 0) {
            throw new IllegalArgumentException("Invalid grade ID.");
        }
        return gradeDAO.deleteGrade(gradeId);
    }

    private BigDecimal validatePercentage(BigDecimal percentage) {
        if (percentage == null) {
            throw new IllegalArgumentException("Grade percentage is required.");
        }
        if (percentage.compareTo(BigDecimal.ZERO) < 0 || percentage.compareTo(new BigDecimal("100")) > 0) {
            throw new IllegalArgumentException("Grade percentage must be between 0 and 100.");
        }
        try {
            return percentage.setScale(2, RoundingMode.UNNECESSARY);
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Grade percentage cannot have more than " + "two decimal places.", e);
        }
    }
}
