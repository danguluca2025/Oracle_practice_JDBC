package jp.co.sss.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jp.co.sss.jdbc.db.DBManager;

/**
 * 
 */
public class JdbcPractice1 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		selectAll();
	}
	public static void selectAll() {
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		
		try {
			connection = DBManager.getConnection();
			
			String sql = "SELECT book_id, book_name, TO_CHAR(release_date,'YYYY/MM/DD') AS release_date,sel_price,genre_name FROM book INNER JOIN book_genre ON book.genre_id = book_genre.genre_id";
			
			preparedStatement = connection.prepareStatement(sql);
			
			resultSet = preparedStatement.executeQuery();
			
			
			
			System.out.println("書籍ID"+ "\t" + "書籍名" + "\t" + "発売日" + "\t" + "価格" + "\t" + "ジャンル");
			while(resultSet.next()) {
				System.out.print(resultSet.getString("book_id") + "\t");
				System.out.print(resultSet.getString("book_name") + "\t");
				System.out.print(resultSet.getString("release_date") + "\t");
				System.out.print(resultSet.getString("sel_price") + "\t");
				System.out.println(resultSet.getString("genre_name") + "\t");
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
