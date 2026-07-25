import java.sql.*;

public class StudentPreparedStmtApp {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "testuser";
        String password = "testpass";

        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con =
                    DriverManager.getConnection(url, user, password);

            
            String createTable = "CREATE TABLE IF NOT EXISTS Student ("
                    + "RollNo INT PRIMARY KEY,"
                    + "Name VARCHAR(30),"
                    + "Address VARCHAR(100))";

            con.createStatement().executeUpdate(createTable);
            System.out.println("Table created successfully.");

            
            Statement stmt = con.createStatement();

            stmt.executeUpdate(
                    "INSERT IGNORE INTO Student VALUES (1, 'Ravi', 'Hyderabad')");

            stmt.executeUpdate(
                    "INSERT IGNORE INTO Student VALUES (2, 'Sai', 'Chennai')");

            stmt.executeUpdate(
                    "INSERT IGNORE INTO Student VALUES (3, 'Kiran', 'Bangalore')");

            System.out.println("Initial records inserted.");

            
            System.out.println("Initial Records:");
            displayRecords(con);

      
            String insertSQL =
                    "INSERT INTO Student (RollNo, Name, Address) VALUES (?, ?, ?)";

            PreparedStatement insertStmt =
                    con.prepareStatement(insertSQL);

            insertStmt.setInt(1, 4);
            insertStmt.setString(2, "Manoj");
            insertStmt.setString(3, "Pune");
            insertStmt.executeUpdate();

            insertStmt.setInt(1, 5);
            insertStmt.setString(2, "Ramesh");
            insertStmt.setString(3, "Mumbai");
            insertStmt.executeUpdate();

            System.out.println("Two new records inserted.");

        
            String updateSQL 
                    "UPDATE Student SET Address = ? WHERE RollNo = ?";

            PreparedStatement updateStmt =
                    con.prepareStatement(updateSQL);

            updateStmt.setString(1, "Delhi");
            updateStmt.setInt(2, 4);
            updateStmt.executeUpdate();

            System.out.println("One record updated.");

            
            String deleteSQL =
                    "DELETE FROM Student WHERE RollNo = ?";

            PreparedStatement deleteStmt =
                    con.prepareStatement(deleteSQL);

            deleteStmt.setInt(1, 5);
            deleteStmt.executeUpdate();

            System.out.println("One record deleted.");

      
            System.out.println("Final Records:");
            displayRecords(con);

            
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    public static void displayRecords(Connection con)
            throws SQLException {

        String selectSQL = "SELECT * FROM Student";

        PreparedStatement selectStmt =
                con.prepareStatement(selectSQL);

        ResultSet rs = selectStmt.executeQuery();

        System.out.println("RollNo\tName\tAddress");

        while (rs.next()) {

            int rollNo = rs.getInt("RollNo");
            String name = rs.getString("Name");
            String address = rs.getString("Address");

            System.out.println(
                    rollNo + "\t" + name + "\t" + address);
        }
    }
}



output:   vit@vit-HP-Pro-Tower-400-G9-PCI-Desktop-PC:~/12p2$ java -cp .:/home/vit/24pa1a12f2/JDBCProject/lib/mysql-connector-j-9.1.0.jar StudentPreparedStmtApp
Table created successfully.
Initial records inserted.
Initial Records:
RollNo	Name	Address
1	Ravi	Hyderabad
2	Sai	Chennai
3	Kiran	Bangalore
Two new records inserted.
One record updated.
One record deleted.
Final Records:
RollNo	Name	Address
1	Ravi	Hyderabad
2	Sai	Chennai
3	Kiran	Bangalore
4	Manoj	Delhi
