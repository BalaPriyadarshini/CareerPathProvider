import java.sql.*;

public class Database {
    static final String URL = "jdbc:mysql://localhost:3306/career_predictor";
    static final String USER = "root";
    static final String PASSWORD = "balapriya2005";

    public static void storeProfile(String name, int coding, int creativity, int communication,
                                    int business, int math, int science, String interest, String career) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "INSERT INTO users (name, coding, creativity, communication, business, math, science, interest, career) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, name);
            stmt.setInt(2, coding);
            stmt.setInt(3, creativity);
            stmt.setInt(4, communication);
            stmt.setInt(5, business);
            stmt.setInt(6, math);
            stmt.setInt(7, science);
            stmt.setString(8, interest);
            stmt.setString(9, career);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}