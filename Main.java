import java.util.Date;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- University System Starting ---");

        // 1. Создаём декана
        Employee dean = new AdministrativeEmployee(1, "Dr. Smith", "smith@uni.edu");

        // 2. Создаём факультет
        Faculty faculty = new Faculty("Computer Science", dean);

        // 3. Создаём кафедру (Institute)
        Institute institute = new Institute("Software Engineering Dept", "Building A");
        faculty.addInstitute(institute);

        // 4. Создаём лектора
        Lecturer lecturer = new Lecturer(2, "Ivan Petrov", "ivan@uni.edu", "AI Systems");
        institute.addResearchAssociate(lecturer);

        // 5. Создаём курс и назначаем лектора
        Course course = new Course(101, "UML Modeling", 32.5f);
        lecturer.teach(course);

        // 6. Создаём проект
        Project project = new Project("New AI Lab", new Date(), new Date());

        // Создаём проект с указанием часов
        lecturer.addProject(project, 100);

        System.out.println("System initialized successfully.");
    }
}