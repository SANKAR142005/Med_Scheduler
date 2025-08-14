public class TestDB {
    public static void main(String[] args) {
        try (java.sql.Connection conn = db.getConnection()) {
            if (conn != null) {
                System.out.println("✅ Database Connected Successfully!");
            } else {
                System.out.println("❌ Failed to connect to the database.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
