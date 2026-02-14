import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.Statement;

public class DbFunctions {
    public Connection connect_to_db(String dbname, String user, String pass) {
        Connection conn = null;
        try {
            Class.forName("org.postgresql.Driver");
            conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/" + dbname, user, pass);
            if(conn != null) {
                System.out.println("Connection Established");
            }
            else {
                System.out.println("Connection Failed");
            }
        }catch (Exception e) {
            System.out.println(e);
        }
        return conn;
    }

    public void createTable1(Connection conn, String table_name) {
        Statement statement;
        try {
            String query = "create table " + table_name + "(id SERIAL, name varchar(200), surname varchar(200), age int, school_id int, primary key(id), foreign key(school_id));";
            statement = conn.createStatement();
            statement.executeUpdate(query);
            System.out.println("Table Created");
        }catch (Exception e) {
            System.out.println(e);
        }
    }

    public void createTable2(Connection conn, String table_name) {
        Statement statement;
        try {
            String query = "create table " + table_name + "(school_id SERIAL, number int, year int, primary key(school_id));";
            statement = conn.createStatement();
            statement.executeUpdate(query);
            System.out.println("Table Created");
        }catch (Exception e) {
            System.out.println(e);
        }
    }

    public void insert_row1(Connection conn, String table_name, String name, String surname, int age, int school_id) {
        Statement statement;
        try {
            String query = String.format("insert into %s(name, surname, age, school_id) values('%s','%s','%s','%s');", table_name, name, surname, age, school_id);
            statement = conn.createStatement();
            statement.executeUpdate(query);
            System.out.println("Row Inserted");
        }catch (Exception e) {
            System.out.println(e);
        }
    }

    public void insert_row2(Connection conn, String table_name, int number, int year) {
        Statement statement;
        try {
            String query = String.format("insert into %s(number, year) values('%s','%s');", table_name, number, year);
            statement = conn.createStatement();
            statement.executeUpdate(query);
            System.out.println("Row Inserted");
        }catch (Exception e) {
            System.out.println(e);
        }
    }
}
