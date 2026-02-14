import java.util.ArrayList;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {

        School school = new School(17, 1998);
        school.displayInfo();

        ArrayList<Person> people = new ArrayList<>();
        people.add(new Student("Aruzhan", "Amerkhanova", 18));
        people.add(new Student("Dana", "Khan", 20));
        people.add(new Teacher("Amirkhan", "Tulkibayev", 40));

        System.out.println("\n Polymorphism ");
        for (Person p : people) {
            p.displayInfo();
        }

        System.out.println("\n Searching ");
        Person found = PersonService.searchByName(people, "Aruzhan");
        if (found != null) {
            System.out.println("Found: " + found);
        }

        System.out.println("\n Filtering (Students only) ");
        for (Student s : PersonService.filterStudents(people)) {
            s.displayInfo();
        }

        System.out.println("\n Sorting by age ");
        PersonService.sortByAge(people);
        for (Person p : people) {
            p.displayInfo();
        }

        DbFunctions db = new DbFunctions();
        Connection conn = db.connect_to_db("school_management_system", "postgres", "mzaaaa123456");
        db.createTable1(conn, "students");
        db.createTable1(conn, "teachers");
        db.createTable2(conn, "schools");
        db.insert_row1(conn, "students", "Aruzhan", "Amerkhanova", 18, 1);
        db.insert_row1(conn, "students", "Dana", "Khan", 20, 1);
        db.insert_row1(conn, "teachers", "Amirkhan", "Tulkibayev", 40, 1);
        db.insert_row2(conn, "schools", 17, 1998);
    }
}

