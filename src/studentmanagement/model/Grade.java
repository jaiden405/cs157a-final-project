package studentmanagement.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Grade {

    private int gradeId;
    private int enrollmentId;
    private BigDecimal percentage;
    private LocalDateTime lastUpdated;

    public Grade() {
    }

    public Grade(int enrollmentId, BigDecimal percentage) {
        this.enrollmentId = enrollmentId;
        this.percentage = percentage;
    }

    public Grade(int gradeId, int enrollmentId, BigDecimal percentage, LocalDateTime lastUpdated) {
        this.gradeId = gradeId;
        this.enrollmentId = enrollmentId;
        this.percentage = percentage;
        this.lastUpdated = lastUpdated;
    }

    public int getGradeId() {
        return gradeId;
    }

    public void setGradeId(int gradeId) {
        this.gradeId = gradeId;
    }

    public int getEnrollmentId() {
        return enrollmentId;
    }

    public void setEnrollmentId(int enrollmentId) {
        this.enrollmentId = enrollmentId;
    }

    public BigDecimal getPercentage() {
        return percentage;
    }

    public void setPercentage(BigDecimal percentage) {
        this.percentage = percentage;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public void setLastUpdated(LocalDateTime lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    @Override
    public String toString() {
        return "Grade #" + gradeId + " | Enrollment #" + enrollmentId + " | " + percentage + "%";
    }
}
