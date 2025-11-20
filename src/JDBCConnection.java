import java.sql.*;

public class JDBCConnection {
    public static void main(String a[]) throws Exception {
        /*
        *   Import
        *   Load and register driver
        *   Create connection
        *   Create statement
        *   Execute statement
        *   Close connection
        * */
        try {
            Class.forName("org.postgresql.Driver");
        } catch(Exception e){
            System.out.println("Error");
        }

        String url = "jdbc:postgresql://localhost:5432/student";
        String username = "postgres";
        String password = "winter24";
        Connection con = null;
//        String sql_query = "Select * from student_detail";
//        String sql_query = "insert into student_detail values(3, 'Sundal', 77)";
//        String sql_query = "update student_detail set marks=88 where name='Sundal'";
        String sql_query = "delete from student_detail where name='Sundal'";

        try {
            con = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            System.out.println("Error connecting to DB");
        }

        System.out.println("Connection established successfully!");
        Statement st = con.createStatement();
        st.execute(sql_query);
//        ---------- For select query ---------
//        ResultSet rs = st.executeQuery(sql_query);
//        Example for printing one column
//        rs.next();
//        String result = rs.getString("name");
//        System.out.println("Result: " + result);
//        ---------  Return all rows ----------
//        while(rs.next()) {
//            System.out.print(rs.getInt(1) + " - ");
//            System.out.print(rs.getString(2) + " - ");
//            System.out.println(rs.getInt(3));
//        }
//        -----------------------------------------
        con.close();
        System.out.println("Connection closed!");
    }
}
