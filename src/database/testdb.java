package database;

import java.sql.Connection;

public class testdb {

	public static void main (String[] args) {
		Connection conn = DBConnection.getConnection();
		if (conn != null) {
			System.out.println("Ket noi thanh cong");
		} else {
			System.out.println("Ko thanh cong");
		}
	}
}
