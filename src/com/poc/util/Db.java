package com.poc.util;


import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;


public class Db {
	private static final String URL = "jdbc:postgresql://localhost:5432/ati_poc";
	private static final String USER = "postgres";
	private static final String PASSWORD = "12345";
	static {
		try {
			Class.forName("org.postgresql.Driver");
		} catch(ClassNotFoundException e) {
			throw new RuntimeException("Postgres JDBC Driver não encontrado no classpath. ",e);
		}
	}
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
}
