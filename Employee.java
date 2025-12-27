public abstract class Employee {
    protected int ssNo;
    protected String name;
    protected String email;
    protected int counter;

    public Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
    }


    public String getName() {
        return name;
    }
}