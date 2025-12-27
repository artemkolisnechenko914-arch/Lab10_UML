import java.util.ArrayList;
import java.util.List;

public class ResearchAssociate extends Employee {
    protected String fieldOfStudy;
    protected List<Participation> projects = new ArrayList<>();

    public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
        super(ssNo, name, email);
        this.fieldOfStudy = fieldOfStudy;
    }

    public void addProject(Project project, int hours) {
        Participation participation = new Participation(project, hours);
        projects.add(participation);
        System.out.println("Employee " + this.name + " assigned to project '" +
                project.getName() + "' for " + hours + " hours.");
    }

    public List<Participation> getProjects() {
        return projects;
    }
}