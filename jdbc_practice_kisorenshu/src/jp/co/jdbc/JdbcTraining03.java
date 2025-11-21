package jp.co.jdbc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcTraining03 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		selectByDeptNo();
	}
	public static void selectByDeptNo() {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		
		try {
			System.out.println("部署番号「deptno」を入力してください");
			String deptNo = reader.readLine();
			
			connection = DBManager.getConnection();
			
			String sql = "SELECT * FROM emp WHERE deptno = ?";
			
			preparedStatement =connection.prepareStatement(sql);
			preparedStatement.setString(1, deptNo);;
			
			resultSet= preparedStatement.executeQuery();
			
			System.out.println("empno\tename\tsuperior\thiredate\tsal\tjob\tdeptno");
			while(resultSet.next()) {
				System.out.print(resultSet.getString("empno") + "\t");
				System.out.print(resultSet.getString("ename") + "\t");
				System.out.print(resultSet.getString("superior") + "\t");
				System.out.print(resultSet.getString("hiredate") + "\t");
				System.out.print(resultSet.getString("sal") + "\t");
				System.out.print(resultSet.getString("job") + "\t");
				System.out.println(resultSet.getString("deptno"));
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
