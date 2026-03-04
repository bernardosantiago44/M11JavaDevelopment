package Person.Student;

public class RegularStudent extends Person {
    private double grade;

    public RegularStudent(String name, int age) {
        super(name, age);
        this.grade = 0.0;
    }

    public void setGrade(double grade) {
        assert grade >= 0 && grade <= 100:  "Grade must be between 0 and 100";
        this.grade = grade;
    }

    public double getGrade() {
        return grade;
    }

    public String getStatus() {
        return grade >= 70 ? "Passed" : "Failed";
    }

    @Override public String getType() {
        return "Scholarship";
    }
}
