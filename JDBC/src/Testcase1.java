import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Testcase1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException  {
		
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection
				("jdbc:oracle:thin:@localhost:1521:xe","ASH","ASH");

		System.out.println("connection Created Successfully");
	   Statement st= con.createStatement(); 	
		st.addBatch("create table emp(eid number,ename varchar2(30),esalary number)");
	st.addBatch("insert into emp values(111,'Ashish',10000)");
	st.addBatch("insert into emp values(222,'Anish',15000)");
	st.addBatch("insert into emp values(333,'Ruman',25000)");
	
	st.addBatch("update emp set esalary=esalary+500 where esalary>10000");
	
	//statement.addBatch("drop table emp");
	
	int[] results = st.executeBatch();
	for (int result:results) {
		System.out.println(result);
		
	}
	st.close();
	con.close();
	System.out.println("Resourse are released successfully.........");
	
	}

}

