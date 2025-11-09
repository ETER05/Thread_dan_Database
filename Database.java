import java.sql.*;

public class Database {
    private String url = "jdbc:mysql://localhost:3306/buku_db";
    private String user = "root";
    private String pass = "";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }

    public void testConnection() {
        try (Connection conn = getConnection()) {
            System.out.println("Connected to MySQL");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT DATABASE()");
            if (rs.next()) {
                System.out.println(("Current DB: " + rs.getString(1)));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void testDatabase() {
        try (Connection conn = getConnection()) {
            String query = "SELECT * FROM buku";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                int year = rs.getInt("year");
                String genre = rs.getString("genre");
                System.out.printf(String.format("%d | %s | %s | %d | %s%n", id, title, author, year, genre));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void testDatabase(int yearFilter) {
        try (Connection conn = getConnection()) {
            String query = "SELECT * FROM buku WHERE year = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, yearFilter);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                int year = rs.getInt("year");
                String genre = rs.getString("genre");
                System.out.printf(String.format("%d | %s | %s | %d | %s%n", id, title, author, year, genre));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}