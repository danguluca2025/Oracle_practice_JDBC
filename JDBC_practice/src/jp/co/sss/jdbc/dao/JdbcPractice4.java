package jp.co.sss.jdbc.dao;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jp.co.sss.jdbc.db.DBManager;

public class JdbcPractice4 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		deleteBook();
	}
	public static void deleteBook() {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		try {
			
			System.out.println("削除する書籍の書籍IDを入力してください");
			String bookId = reader.readLine();
			
			String sql = "DELETE FROM book WHERE book_id = ?";
			connection = DBManager.getConnection();
			
			preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1,bookId);
			
			preparedStatement.executeUpdate();
			
		}catch (Exception e) {
			e.printStackTrace();
		}finally {
			DBManager.close(preparedStatement);
			DBManager.close(connection);
		}
	}

}
