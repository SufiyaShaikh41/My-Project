import java.sql.*;

public class EmployeeData {
    public static void main(String[] args) throws SQLException {

        //step1: load the driver
        DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

        //step2: create connection with database
        Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/cts","root","TIGER");
        if(connection!=null)
            System.out.println("connection successful");
        else
            System.out.println("some problem in connection");
        
        //step3: create statement to execute sql query
        Statement statement=connection.createStatement();

        //step4:for execution
        ResultSet resultSet=statement.executeQuery("select * from employee");
        while(resultSet.next())

        System.out.println(resultSet.getInt(1)+"\t"+resultSet.getString(2)+"\t"+resultSet.getFloat(3));

        //or
        //resultSet.next();
        //System.out.println(resultSet.getInt("id")+"\t"+resultSet.getString("name")+"\t"+resultSet.getFloat("salary"));
    }
}
/*
ResultSet
          pointer
                     beforeFirst--default pointer position
                     First
                     1
                     2
                     3
                     last
 */