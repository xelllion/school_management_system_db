import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PersonService {

    public static Person searchByName(List<Person> people, String name) {
        for (Person p : people) {
            if (p.getName().equals(name)) {
                return p;
            }
        }
        return null;
    }

    public static List<Student> filterStudents(List<Person> people) {
        List<Student> students = new ArrayList<>();
        for (Person p : people) {
            if (p instanceof Student) {
                students.add((Student) p);
            }
        }
        return students;
    }

    public static void sortByAge(List<Person> people) {
        people.sort(Comparator.comparing(Person::getAge));
    }
}
