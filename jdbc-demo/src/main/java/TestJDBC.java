import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class TestJDBC {

    private static final String URL = "jdbc:postgresql://localhost:5432/isimm_lab2";
    private static final String USER = "postgres";
    private static final String PASSWORD = "123456789";

    public static void main(String[] args) {
        try {
            Class.forName("org.postgresql.Driver");

            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to: " + connection.getMetaData().getURL());

            // 2
            Statement statement = connection.createStatement();
            ResultSet rs = statement.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | "
                        + rs.getString("name") + " | "
                        + rs.getString("section") + " | "
                        + rs.getDouble("grade"));
            }
            rs.close();
            statement.close();

            // 3
            PreparedStatement ps = connection.prepareStatement("SELECT * FROM students WHERE section = ?");
            ps.setString(1, "GL");
            ResultSet rsGL = ps.executeQuery();
            System.out.println("GL students:");
            while (rsGL.next()) {
                System.out.println(rsGL.getInt("id") + " | "
                        + rsGL.getString("name") + " | "
                        + rsGL.getString("section") + " | "
                        + rsGL.getDouble("grade"));
            }
            rsGL.close();
            ps.close();

            // 4
            PreparedStatement insert = connection.prepareStatement("INSERT INTO students (name, section, grade) VALUES (?, ?, ?)");
            insert.setString(1, "Omar");
            insert.setString(2, "GL");
            insert.setDouble(3, 13.0);
            System.out.println("INSERT: " + insert.executeUpdate() + " row(s)");
            insert.close();

            PreparedStatement update = connection.prepareStatement("UPDATE students SET grade = ? WHERE name = ?");
            update.setDouble(1, 16.0);
            update.setString(2, "Sarra");
            System.out.println("UPDATE: " + update.executeUpdate() + " row(s)");
            update.close();

            PreparedStatement delete = connection.prepareStatement(
                    "DELETE FROM students WHERE name = ?");
            delete.setString(1, "Omar");
            System.out.println("DELETE: " + delete.executeUpdate() + " row(s)");
            delete.close();

            // 5
            Statement check = connection.createStatement();
            ResultSet rsCheck = check.executeQuery("SELECT * FROM students");
            System.out.println("Final content:");
            while (rsCheck.next()) {
                System.out.println(rsCheck.getInt("id") + " | "
                        + rsCheck.getString("name") + " | "
                        + rsCheck.getString("section") + " | "
                        + rsCheck.getDouble("grade"));
            }
            rsCheck.close();
            check.close();

            connection.close();
        } catch (ClassNotFoundException e) {
            System.out.println("Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("SQL error: " + e.getMessage());
        }
    }
}
