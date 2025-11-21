package jp.co.jdbc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class JdbcTraining04 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		selectBetween();
	}
	/**
	 * 
	 */
	public static void selectBetween() {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		
		try {
			System.out.println("給与の範囲検索をします。");
			System.out.println("最小値");
			String salMin = reader.readLine();
			
			System.out.println("最大値");
			String salMax = reader.readLine();
			
			connection = DBManager.getConnection();
			
			String sql = "SELECT ename, sal, job FROM emp WHERE sal >= ? AND sal <= ?";
			
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, salMin);
			preparedStatement.setString(2, salMax);
			
			resultSet= preparedStatement.executeQuery();
			
//			System.out.println("ename\tsal\tjob");
			System.out.println("社員名" + "\t" + "給与" + "\t" + "職種");
			while(resultSet.next()) {
				System.out.print(resultSet.getString("ename") + "\t");
				System.out.print(resultSet.getString("sal") + "\t");
				System.out.println(resultSet.getString("job"));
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
