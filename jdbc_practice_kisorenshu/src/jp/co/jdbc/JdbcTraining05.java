package jp.co.jdbc;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class JdbcTraining05 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		insertDeptTab();
	}
	/**
	 * 
	 */
	/**
	 * 
	 */
	public static void insertDeptTab() {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			System.out.println("部署を新規登録します。");
			System.out.println("部署名を入力してください。");
			String dName = reader.readLine();
			
			System.out.println("場所を入力してください。");
			String dLoc = reader.readLine();
			
			connection = DBManager.getConnection();
			
			String sql = "INSERT INTO dept VALUES (dept_seq.NEXTVAL, ?, ?)";
			
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, dName);
			preparedStatement.setString(2, dLoc);
			
			//
			preparedStatement.executeUpdate();
			System.out.println("部署を登録しました。");
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			DBManager.close(preparedStatement);
			DBManager.close(connection);
		}
	}

}
