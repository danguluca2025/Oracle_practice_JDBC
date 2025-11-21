package jp.co.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcTraining02 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		selectAllEmployee();
	}
	public static void selectAllEmployee() {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		
		try {
			connection = DBManager.getConnection();
			
			String sql = "SELECT empno, ename, dname FROM emp INNER JOIN dept ON emp.deptno = dept.deptno";
			
			preparedStatement = connection.prepareStatement(sql);
			
			resultSet = preparedStatement.executeQuery();
			
			System.out.println("社員NO" + "\t" + "社員名" + "\t" + "部署");
			while(resultSet.next()) {
				System.out.print(resultSet.getString("empno") + "\t");
				System.out.print(resultSet.getString("ename") + "\t");
				System.out.println(resultSet.getString("dname"));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			DBManager.close(resultSet);
			DBManager.close(preparedStatement);
			DBManager.close(connection);
		}
	}

}
