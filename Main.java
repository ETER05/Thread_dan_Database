public class Main {
    public static void main(String[] args) {
        Database db = new Database();
        db.testConnection();

        System.out.println("\nTanpa Thread");
        db.testDatabase();
        System.out.println("\nTahun 2015");
        db.testDatabase(2015);
        System.out.println("\nTahun 2020");
        db.testDatabase(2020);

        // ===
        System.out.println("\nDengan Thread");
        ThreadBuku tahun2015 = new ThreadBuku(db, 2015);
        ThreadBuku tahun2020 = new ThreadBuku(db, 2020);

        tahun2015.setName("Thread-2015");
        tahun2020.setName("Thread-2020");

        tahun2015.start();
        tahun2020.start();

        try {
            tahun2015.join();
            tahun2020.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}