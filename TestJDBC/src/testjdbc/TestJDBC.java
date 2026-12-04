package testjdbc;
import java.sql.*;

public class TestJDBC {

    static String url = "jdbc:mysql://localhost:3306/isimm_lab2";
    static String user = "root";
    static String password = "Mahdi1925!";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(url, user, password)) {
            System.out.println("Connected to isimm_lab2\n");
            System.out.println("----- All students --------");
            displayAll(con);

            System.out.println("\n--------Section GL -------");
            String sqlGL = "SELECT * FROM students WHERE section = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlGL)) {
                ps.setString(1, "GL");
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        printStudent(rs);
                    }
                }
            }

            String sqlInsert = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(sqlInsert)) {
                ps.setString(1, "3abdesslam");
                ps.setString(2, "RT");
                ps.setDouble(3, 13.5);
                int rows = ps.executeUpdate();
                System.out.println("\nINSERT: " + rows + " row(s) affected");
            }

            String sqlUpdate = "UPDATE students SET grade = ? WHERE name = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlUpdate)) {
                ps.setDouble(1, 16.0);
                ps.setString(2, "Sarra");
                int rows = ps.executeUpdate();
                System.out.println("UPDATE: " + rows + " row(s) affected");
            }

            String sqlDelete = "DELETE FROM students WHERE name = ?";
            try (PreparedStatement ps = con.prepareStatement(sqlDelete)) {
                ps.setString(1, "Youssef");
                int rows = ps.executeUpdate();
                System.out.println("DELETE: " + rows + " row(s) affected");
            }

            System.out.println("\n-------- Final table content------");
            displayAll(con);

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState() + ", code: " + e.getErrorCode());
        }
    }

    static void displayAll(Connection con) throws SQLException {
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {
            while (rs.next()) {
                printStudent(rs);
            }
        }
    }

    static void printStudent(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        String section = rs.getString("section");
        double grade = rs.getDouble("grade");
        System.out.println(id + " | " + name + " | " + section + " | " + grade);
    }
}