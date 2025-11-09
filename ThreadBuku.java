import java.sql.*;

public class ThreadBuku extends Thread {
    private int yearFilter;
    private Database db;

    public ThreadBuku(Database db, int yearFilter){
        this.db = db;
        this.yearFilter = yearFilter;
    }

    @Override
    public void run() {
        try (Connection conn = db.getConnection()) {
            System.out.println(getName() + " terhubung ke database!");

            String query = "SELECT * FROM buku WHERE year = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, yearFilter);
            ResultSet rs = ps.executeQuery();

            // kumpulkan semua hasil dulu
            StringBuilder sb = new StringBuilder();
            sb.append("\n=== Data Buku Tahun ").append(yearFilter).append(" ===\n");
            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                int year = rs.getInt("year");
                String genre = rs.getString("genre");

                sb.append(String.format("%d | %s | %s | %d | %s%n", id, title, author, year, genre));
            }
            sb.append("==============================\n");

            // tampilkan hasil sekaligus agar tidak bercampur
            synchronized(System.out) {
                System.out.print(sb.toString());
            }

        } catch (SQLException e) {
            System.out.println(getName() + " gagal koneksi: " + e.getMessage());
        }
    }
}