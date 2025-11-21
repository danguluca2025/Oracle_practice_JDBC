package jp.co.sss.jdbc.dao;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jp.co.sss.jdbc.db.DBManager;

public class JdbcPractice6 {
	public static void main(String[] args){
		findByNameAndPrice();
	}
	public static void findByNameAndPrice() {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		
		try {
			System.out.println("飲料名を入力してください");
			String drinkName = reader.readLine();
			System.out.println("価格を入力してください");
			String selPrice = reader.readLine();
			
			connection = DBManager.getConnection();
			
			String sql = "SELECT drink_name,TO_CHAR(release_date,'YYYY-MM-DD') AS release_date,sel_price,drink_genre.genre_name FROM drink LEFT OUTER JOIN drink_genre ON drink.genre_id = drink_genre.genre_id WHERE drink_name LIKE ? OR sel_price >= ?";
			preparedStatement = connection.prepareStatement(sql);
			 
			preparedStatement.setString(1,"%" + drinkName + "%");
			preparedStatement.setString(2,selPrice);
			
			resultSet = preparedStatement.executeQuery();
			
			System.out.println("飲料名" + "\t" + "発売日" + "\t" + "価格" + "\t" + "ジャンル");
			
			while(resultSet.next()) {
				 System.out.print(resultSet.getString("drink_name") + "\t");
				 System.out.print(resultSet.getString("release_date") + "\t");
				 System.out.print(resultSet.getString("sel_price") + "\t");
				 System.out.println(resultSet.getString("genre_name"));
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
