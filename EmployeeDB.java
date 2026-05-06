import java.sql.*;

public class EmployeeDB {
    static final String URL = "jdbc:mysql://localhost:3306/empdb";
    static final String USER = "root";
    static final String PASS = "your_password"; // change this

    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection(URL, USER, PASS);

        // Insert
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO employees(name,dept,salary) VALUES(?,?,?)");
        ps.setString(1, "Alice"); ps.setString(2, "IT"); ps.setDouble(3, 55000);
        ps.executeUpdate();
        System.out.println("Employee inserted.");

        // Read
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM employees");
        System.out.println("\nID | Name  | Dept | Salary");
        while (rs.next()) {
            System.out.println(rs.getInt(1)+" | "+rs.getString(2)+" | "
                +rs.getString(3)+" | "+rs.getDouble(4));
        }

        con.close();
        System.out.println("Connection closed.");
    }
}