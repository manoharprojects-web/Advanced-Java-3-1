import java.sql.*;

public class SResultSet {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "testuser";
        String password = "testpass";

        try {

            
            Class.forName("com.mysql.cj.jdbc.Driver");

            
            Connection con =
                    DriverManager.getConnection(url, user, password);

         
            Statement st = con.createStatement(
                    ResultSet.TYPE_SCROLL_INSENSITIVE,
                    ResultSet.CONCUR_READ_ONLY
            );

           
            ResultSet rs =
                    st.executeQuery("SELECT * FROM Student");
                                                
            System.out.println("Records in Forward Direction:");
            System.out.println("RollNo\tName\t\tAddress");
            System.out.println("--------------------------------");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("RollNo") + "\t" +
                        rs.getString("Name") + "\t\t" +
                        rs.getString("Address")
                );
            }

     
            System.out.println("\nRecords in Backward Direction:");
            System.out.println("RollNo\tName\t\tAddress");
            System.out.println("--------------------------------");

            while (rs.previous()) {

                System.out.println(
                        rs.getInt("RollNo") + "\t" +
                        rs.getString("Name") + "\t\t" +
                        rs.getString("Address")
                );
            }

            
            rs.first();

            System.out.println("\nFirst Record:");

            System.out.println(
                    "Row " + rs.getRow() + ": " +
                    rs.getInt("RollNo") + "\t" +
                    rs.getString("Name") + "\t\t" +
                    rs.getString("Address")
            );

          
            rs.last();

            System.out.println("\nLast Record:");

            System.out.println(
                    "Row " + rs.getRow() + ": " +
                    rs.getInt("RollNo") + "\t" +
                    rs.getString("Name")+ "\t\t" +
                    rs.getString("Address")
                    );
                    con.close();
                    }
                    catch (Exception e){
                    e.printStackTrace();
                    }
                    }
                    }
                    
  OUTPUT : vit@vit-HP-Pro-Tower-400-G9-PCI-Desktop-PC:~/12p2/JDBCProject$ java -cp .:/home/vit/24pa1a12f2/JDBCProject/lib/mysql-connector-j-9.1.0.jar SResultSet
Records in Forward Direction:
RollNo	Name		Address
--------------------------------
1	Ravi		Hyderabad
2	Sai		Chennai
3	Kiran		Bangalore
4	Manoj		Delhi

Records in Backward Direction:
RollNo	Name		Address
--------------------------------
4	Manoj		Delhi
3	Kiran		Bangalore
2	Sai		Chennai
1	Ravi		Hyderabad

First Record:
Row 1: 1	Ravi		Hyderabad

Last Record:
Row 4: 4	Manoj		Delhi
vit@vit-HP-Pro-Tower-400-G9-PCI-Desktop
                    
                    
                    
                    
                    
