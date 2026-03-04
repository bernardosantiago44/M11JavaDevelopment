package Person.Student;

public abstract class Person {
    private String Name;
    private int Age;

    public Person(String name, int age) {
        this.Name = name;
        this.Age = age;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getAge() {
        return Age;
    }

    public void setAge(int age) {
        Age = age;
    }

    public String getType() { return ""; }
}
