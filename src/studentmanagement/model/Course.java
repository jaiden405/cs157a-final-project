package studentmanagement.model;

public class Course {
    private int courseId;
    private String courseCode;
    private String courseName;
    private int credits;
    private int departmentId;
    private int instructorId;
    private int capacity;
    private boolean isOpen;
    
    public Course() {
    	
    }

    public Course(String courseCode, String courseName, int credits, int departmentId, int instructorId, int capacity, boolean isOpen) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.departmentId = departmentId;
        this.instructorId = instructorId;
        this.capacity = capacity;
        this.isOpen = isOpen;
    }

    public Course(int courseId, String courseCode, String courseName, int credits, int departmentId, int instructorId, int capacity, boolean isOpen) {
        this.courseId = courseId;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.departmentId = departmentId;
        this.instructorId = instructorId;
        this.capacity = capacity;
        this.isOpen = isOpen;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(int departmentId) {
        this.departmentId = departmentId;
    }

    public int getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(int instructorId) {
        this.instructorId = instructorId;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isOpen() {
        return isOpen;
    }

    public void setOpen(boolean isOpen) {
        this.isOpen = isOpen;
    }

    @Override
    public String toString() {
        return courseCode + " - " + courseName;
    }
}

