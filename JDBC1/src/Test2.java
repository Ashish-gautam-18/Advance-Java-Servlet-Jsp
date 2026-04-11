import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Test2 {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection
				("jdbc:oracle:thin:@localhost:1521:xe","ASH","ASH");

		System.out.println("connection Created Successfullu");
	   Statement statement= con.createStatement(); 	
		statement.addBatch("create table emp1(eid number,ename varchar2(30),esalary number)");
	statement.addBatch("insert into emp1 values(111,'Ashish',10000)");
	statement.addBatch("insert into emp1 values(222,'Anish',15000)");
	statement.addBatch("insert into emp1 values(333,'Ruman',25000)");
	statement.addBatch("insert into emp1 values(444,'rajnish',665000)");
	
	statement.addBatch("update emp1 set esalary=esalary+600 where esalary>10000");
	
	//statement.addBatch("drop table emp1");
	
	int[] results = statement.executeBatch();
	for (int result:results) {
		System.out.println(result);
		
	}
	statement.close();
	con.close();
	System.out.println("Resourse are released successfully.........");
	
	}

}

