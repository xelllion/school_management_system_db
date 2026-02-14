import java.util.Objects;

public class Student extends Person {

    public Student(String name, String surname, int age) {
        super(name, surname, age);
    }

    @Override
    public void displayInfo() {
        System.out.println(
                "Student " + getName() + " " + getSurname() + " is " + getAge()
        );
    }

    @Override
    public String toString() {
        return "Student: " + getName() + " " + getSurname() + ", age " + getAge();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student s = (Student) o;
        return getAge() == s.getAge()
                && getName().equals(s.getName())
                && getSurname().equals(s.getSurname());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getSurname(), getAge());
    }
}
