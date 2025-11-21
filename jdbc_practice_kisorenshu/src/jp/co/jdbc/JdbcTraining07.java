package jp.co.jdbc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class JdbcTraining07 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		deptDelete();
	}
	public static void deptDelete() {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			System.out.println("部署を削除します。");
			
			System.out.println("部署 NO を入力してください。");
			String deptNo = reader.readLine();
			
			connection = DBManager.getConnection();
			
			String sql = "DELETE FROM dept WHERE deptno = ?";
			
			preparedStatement = connection.prepareStatement(sql);
			
			preparedStatement.setString(1, deptNo);
			
			preparedStatement.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			DBManager.close(preparedStatement);
			DBManager.close(connection);
		}
		
	}

}
