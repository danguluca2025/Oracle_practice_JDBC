package jp.co.sss.jdbc.dao;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jp.co.sss.jdbc.db.DBManager;

public class JdbcPractice3 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		updateBook();
	}
	public static void updateBook() {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			System.out.println("変更する書籍のIDを入力してください");
			String bookId = reader.readLine();
			
			System.out.println("書籍名を入力してください");
			String bookName = reader.readLine();
			System.out.println("発売日を入力してください");
			String releaseDate = reader.readLine();
			System.out.println("価格を入力してください");
			String selPrice = reader.readLine();
			System.out.println("ジャンルIDを入力してください");
			System.out.println("1:絵本");
			System.out.println("2:技術");
			System.out.println("3:娯楽");
			System.out.println("4:ビジネス");
			System.out.println("5:音楽");
			String genreId = reader.readLine();
			
			connection = DBManager.getConnection();
			
			String sql = "UPDATE book SET book_name = ?, release_date = ?,sel_price = ?,genre_id = ? WHERE book_id = ?";
			
			preparedStatement = connection.prepareStatement(sql);
			
			preparedStatement.setString(1, bookName);
			preparedStatement.setString(2, releaseDate);
			preparedStatement.setString(3, selPrice);
			preparedStatement.setString(4, genreId);
			preparedStatement.setString(5, bookId);
			
			
			preparedStatement.executeUpdate();;
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			DBManager.close(preparedStatement);
			DBManager.close(connection);
		}
	}

}
