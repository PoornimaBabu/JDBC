import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class PrepareStmt {
    public static void main(String a[]) throws Exception {
        try {
            Class.forName("org.postgresql.Driver");
        } catch(Exception e){
            System.out.println("Error");
        }

        String url = "jdbc:postgresql://localhost:5432/student";
        String username = "postgres";
        String password = "winter24";
        Connection con = null;
        String sql_query = "insert into student_detail values(?, ?, ?)";

        try {
            con = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            System.out.println("Error connecting to DB");
        }

        int sid = 3;
        String name = "Sundal";
        int marks = 77;


        System.out.println("Connection established successfully!");
        PreparedStatement st = con.prepareStatement(sql_query);
        st.setInt(1, sid);
        st.setString(2, name);
        st.setInt(3, marks);

        st.execute();
//
        con.close();
        System.out.println("Connection closed!");
    }
}
