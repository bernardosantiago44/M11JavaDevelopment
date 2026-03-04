package Person.Student;

public class ScholarshipStudent extends Person {
    private double grade;

    public ScholarshipStudent(String name, int age, double grade) {
        super(name, age);
        this.grade = grade;
    }

    public String getStatus() {
        return grade >= 70 ? "Passed" : "Failed";
    }

    @Override public String getType() {
        return "Scholarship";
    }
}
