package jp.co.jdbc;

import java.sql.Connection;

public class JdbcTraining01 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		Connection connection = null;
		
		try {
			connection = DBManager.getConnection();
		}catch(Exception e) {
			e.printStackTrace();
		}finally {
			DBManager.close(connection);
		}
	}

}
