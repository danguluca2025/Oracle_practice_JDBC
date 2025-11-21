package jp.co.jdbc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class JdbcTraining06 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		dUpdate();
	}
	public static void dUpdate() {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			System.out.println("部署を変更します。");
			System.out.println("部署 NO を入力してください。");
			String deptNo = reader.readLine();
			
			System.out.println("部署名を入力してください。");
			String dName = reader.readLine();
			
			System.out.println("場所を入力してください。");
			String dLoc = reader.readLine();
			
			connection = DBManager.getConnection();
			
			String sql = "UPDATE dept SET dname = ?, loc = ? WHERE deptno = ?";
			
			preparedStatement = connection.prepareStatement(sql);
			
			preparedStatement.setString(1, dName);
			preparedStatement.setString(2, dLoc);
			preparedStatement.setString(3, deptNo);
			
			preparedStatement.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			DBManager.close(preparedStatement);
			DBManager.close(connection);
		}
	}

}
