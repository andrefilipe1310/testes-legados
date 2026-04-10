package com.poc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.poc.model.User;
import com.poc.util.Db;

public class UserDao {
	public User findByLogin(String login) throws Exception {
		String sql = "select id, login, nome, senha_hash, ativo from usuario where login = ?";
		try(Connection c = Db.getConnection(); PreparedStatement ps = c.prepareStatement(sql)){
			ps.setString(1,login);
			try(ResultSet rs = ps.executeQuery()){
				if(!rs.next()) return null;
				User user = new User();
				user.setId(rs.getInt("id"));
				user.setLogin(rs.getString("login"));
				user.setName(rs.getString("nome"));
				user.setPasswordHash(rs.getString("senha_hash"));
				user.setActive(rs.getBoolean("ativo"));
				return user;
			}
		}
	}
}
