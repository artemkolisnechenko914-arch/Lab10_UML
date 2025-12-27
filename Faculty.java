import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private Employee dean;
    private List<Institute> institutes = new ArrayList<>();

    public Faculty(String name, Employee dean) {
        this.name = name;
        this.dean = dean;
    }

    public void addInstitute(Institute institute) {
        institutes.add(institute);
    }
}