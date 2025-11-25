import java.util.LinkedList;

public class CourseList {
    private LinkedList<Course> courses;

    public CourseList() {
        this.courses = new LinkedList<Course>();
    }

    public LinkedList<Course> getCourses() {
        return this.courses;
    }

    // Adds a course to the list
    public void addCourse(Course course) {
        this.courses.add(course);
    }

    // Removes a course by name
    public void removeCourse(String courseName) {
        this.courses.removeIf(course -> course.getName().equals(courseName));
    }

}
