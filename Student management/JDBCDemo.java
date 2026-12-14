
import java.sql.*;
import java.util.Scanner;
public class JDBCDemo {
    static final String URL ="jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASSWORD = "Test@12345";
    static void addStudent(Connection con, Scanner sc)
        throws SQLException {
        String query ="INSERT INTO students VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks.");
            ps.close();
            return;
        }
        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setDouble(3, marks);
        int rows = ps.executeUpdate();
        System.out.println(rows + " student added successfully.");
        ps.close();
    }
    static void displayStudents(Connection con)
        throws SQLException {
        String query = "SELECT * FROM students";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        System.out.println("\nID\tName\t\tMarks");
        while (rs.next()) {
            System.out.println(
                rs.getInt("id") + "\t" +
                rs.getString("name") + "\t\t" +
                rs.getDouble("marks")
            );
        }
        rs.close();
        st.close();
    }
    static void updateStudent(Connection con, Scanner sc)
        throws SQLException {
        String query ="UPDATE students SET name = ?, marks = ? WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        System.out.print("Enter Student ID to update: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter New Name: ");
        String name = sc.nextLine();
        System.out.print("Enter New Marks: ");
        double marks = sc.nextDouble();
        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks.");
            ps.close();
            return;
        }
        ps.setString(1, name);
        ps.setDouble(2, marks);
        ps.setInt(3, id);
        int rows = ps.executeUpdate();
        if (rows > 0)
            System.out.println("Student updated successfully.");
        else
            System.out.println("Student not found.");

        ps.close();
    }
    static void deleteStudent(Connection con, Scanner sc)
        throws SQLException {
        String query = "DELETE FROM students WHERE id = ?";
        PreparedStatement ps = con.prepareStatement(query);
        System.out.print("Enter Student ID to delete: ");
        int id = sc.nextInt();
        ps.setInt(1, id);
        int rows = ps.executeUpdate();
        if (rows > 0)
            System.out.println("Student deleted successfully.");
        else
            System.out.println("Student not found.");

        ps.close();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try (Connection con =DriverManager.getConnection(URL, USER, PASSWORD)){
            System.out.println("Database connected successfully!");
            String createTable =
                "CREATE TABLE IF NOT EXISTS students (" +
                "id INT PRIMARY KEY, " +
                "name VARCHAR(50), " +
                "marks DOUBLE)";
            try (Statement st = con.createStatement()) {
                st.executeUpdate(createTable);
            }
            int choice;
            do {
                System.out.println("\n===== STUDENT DATABASE =====");
                System.out.println("1. Add Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                try {
                    switch (choice) {
                        case 1:
                            addStudent(con, sc);
                            break;

                        case 2:
                            displayStudents(con);
                            break;

                        case 3:
                            updateStudent(con, sc);
                            break;

                        case 4:
                            deleteStudent(con, sc);
                            break;

                        case 5:
                            System.out.println("Exiting...");
                            break;

                        default:
                            System.out.println("Invalid choice.");
                    }
                } catch (SQLException e) {
                    System.out.println("Operation failed: " +
                                       e.getMessage());
                }

            } while (choice != 5);

        } catch (SQLException e) {
            System.out.println("Database connection failed: " +
                               e.getMessage());
        }

        sc.close();
    }
}
