import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchAssociate {
    private List<Course> courses = new ArrayList<>();

    public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email, fieldOfStudy);
    }

    public void teach(Course course) {
        courses.add(course);
        System.out.println("Lecturer " + this.name + " is now teaching " + course.getName());
    }
}