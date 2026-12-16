import java.util.ArrayList;
import java.util.List;

public class RegistrationSystem {
    private List<Student> students;
    private List<Course> courses;

    public RegistrationSystem() {
        this.students = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public boolean addStudent(String id, String name) {
        if (findStudent(id) != null) {
            return false; // الطالب موجود مسبقاً
        }
        students.add(new Student(id, name));
        return true;
    }

    public boolean addCourse(String code, String title, int capacity) {
        if (findCourse(code) != null || capacity <= 0) {
            return false; // المادة موجودة أو السعة غير صحيحة
        }
        courses.add(new Course(code, title, capacity));
        return true;
    }

    public void displayAvailableCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        System.out.println("\n--- Available Courses ---");
        for (Course c : courses) {
            System.out.println(c.getCourseCode() + " - " + c.getTitle() +
                    " (" + c.getEnrolledCount() + "/" + c.getCapacity() + ")");
        }
    }

    public boolean registerStudent(String studentId, String courseCode) {
        Student student = findStudent(studentId);
        Course course = findCourse(courseCode);

        if (student == null || course == null) {
            return false; // طالب أو مادة غير موجودة
        }
        if (course.isFull()) {
            return false; // المادة ممتلئة
        }
        if (student.getRegisteredCourses().contains(course)) {
            return false; // الطالب مسجل بالمادة مسبقاً
        }

        student.enrollCourse(course);
        course.incrementEnrollment();
        return true;
    }

    public void displayStudentCourses(String studentId) {
        Student student = findStudent(studentId);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        System.out.println("\n--- Courses for " + student.getName() + " ---");
        List<Course> list = student.getRegisteredCourses();
        if (list.isEmpty()) {
            System.out.println("No registered courses yet.");
        } else {
            for (Course c : list) {
                System.out.println(c.getCourseCode() + " - " + c.getTitle());
            }
        }
    }

    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getStudentId().equalsIgnoreCase(id)) return s;
        }
        return null;
    }

    public Course findCourse(String code) {
        for (Course c : courses) {
            if (c.getCourseCode().equalsIgnoreCase(code)) return c;
        }
        return null;
    }
}
