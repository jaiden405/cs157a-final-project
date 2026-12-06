package studentmanagement.ui;
import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import java.awt.Dimension;
public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setMinimumSize(new Dimension(850, 550));
        setLocationRelativeTo(null);
        JTabbedPane tabs = new JTabbedPane(SwingConstants.TOP);
        tabs.addTab("Students", new StudentPanel());
        tabs.addTab("Courses", new CoursePanel());
        tabs.addTab("Enrollments", new EnrollmentPanel());
        tabs.addTab("Grades", new GradePanel());
        add(tabs);
    }
}