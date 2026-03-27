import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class Insert {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/CSK", "root", "root"
            );

            String query = "INSERT INTO student (id, name) VALUES (?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, 3);
            pst.setString(2, "Ravi");

            int rows = pst.executeUpdate();
            System.out.println(rows + " record inserted.");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}