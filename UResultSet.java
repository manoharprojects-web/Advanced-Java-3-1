import java.sql.*;

class UResultSet {

    public static void main(String[] args) throws Exception {

       
        String url = "jdbc:mysql://localhost:3306/testdb";
        String user = "testuser";
        String password = "testpass";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");


            Connection con =
                    DriverManager.getConnection(url, user, password);

            Statement st = con.createStatement(
                    ResultSet.TYPE_SCROLL_SENSITIVE,
                    ResultSet.CONCUR_UPDATABLE
            );

           
            ResultSet rs = st.executeQuery(
                    "SELECT * FROM Student"
            );

           

            if (rs.last()) {

                rs.deleteRow();

                System.out.println(
                    "Last student record deleted successfully."
                );

            } else {

                System.out.println(
                    "No student records are available."
                );
            }

      

            rs.moveToInsertRow();

         
            rs.updateInt("RollNo", 105);

            rs.updateString(
                    "Name",
                    "John Doe"
            );

            rs.updateString(
                    "Address",
                    "Hyderabad"
            );

         
            rs.insertRow();

            System.out.println(
                "New student record inserted successfully."
            );

   
            rs.moveToCurrentRow();

            rs.close();

            st.close();

            con.close();

        } catch (Exception e) {

            System.out.println(
                "Error: " + e.getMessage()
            );

        }
    }
}

OUTPUT : vit@vit-HP-Pro-Tower-400-G9-PCI-Desktop-PC:~/12p2/JDBCProject$ java -cp "lib/mysql-connector-j-9.1.0.jar:." UResultSet
Last student record deleted successfully.
New student record inserted successfully.
