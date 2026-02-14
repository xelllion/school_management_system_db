import java.util.Objects;

public class Teacher extends Person {

    public Teacher(String name, String surname, int age) {
        super(name, surname, age);
    }

    @Override
    public void displayInfo() {
        System.out.println(
                "Teacher " + getName() + " " + getSurname() + " is " + getAge()
        );
    }

    @Override
    public String toString() {
        return "Teacher{name='" + getName() +
                "', surname='" + getSurname() +
                "', age=" + getAge() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Teacher)) return false;
        Teacher t = (Teacher) o;
        return getAge() == t.getAge()
                && getName().equals(t.getName())
                && getSurname().equals(t.getSurname());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getName(), getSurname(), getAge());
    }
}


