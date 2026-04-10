package com.poc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.poc.model.Ticket;
import com.poc.util.Db;

public class TicketDao {
	public List<Ticket> listLatest(int limit) throws Exception{
		String sql = "select id, codigo, descricao, status, prioridade, categoria, aberto_em, fechado_em "
				+"from chamado "
				+"where coalesce(status, '') <> 'EXCLUIDO' "
				+"order by aberto_em desc "
				+"limit ?";
		List<Ticket> tickets = new ArrayList<Ticket>();
		try(Connection connection = Db.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql)){
				
			preparedStatement.setInt(1,limit);
			try(ResultSet resultSet = preparedStatement.executeQuery()){
				while(resultSet.next()){
					Ticket ticket = mapTicketBase(resultSet);
					
					tickets.add(ticket);
				}
				return tickets;
			}
		}
	}

	public Ticket findById(long id) throws Exception {
		String sql = "select id, codigo, descricao, status, prioridade, categoria, aberto_em, fechado_em, "
				+ "solicitante_nome, solicitante_contato, canal_entrada, setor, local "
				+ "from chamado "
				+ "where id = ? and coalesce(status, '') <> 'EXCLUIDO'";

		try (Connection connection = Db.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
			preparedStatement.setLong(1, id);
			try (ResultSet resultSet = preparedStatement.executeQuery()) {
				if (!resultSet.next()) {
					return null;
				}

				Ticket ticket = mapTicketBase(resultSet);
				ticket.setApplicantName(resultSet.getString("solicitante_nome"));
				ticket.setApplicantContact(resultSet.getString("solicitante_contato"));
				ticket.setInputChannel(resultSet.getString("canal_entrada"));
				ticket.setDepartment(resultSet.getString("setor"));
				ticket.setLocation(resultSet.getString("local"));
				return ticket;
			}
		}
	}

	public int update(long id, String applicantName,
			String applicantContact, String inputChannel,
			String department, String location,
			String category, String priority,
			String description, String status) throws Exception {

		String sql = "update chamado set "
				+ "solicitante_nome = ?, "
				+ "solicitante_contato = ?, "
				+ "canal_entrada = ?, "
				+ "setor = ?, "
				+ "local = ?, "
				+ "categoria = ?, "
				+ "prioridade = ?, "
				+ "descricao = ?, "
				+ "status = ?, "
				+ "fechado_em = case when ? = 'RESOLVIDO' then coalesce(fechado_em, now()) else null end "
				+ "where id = ? and coalesce(status, '') <> 'EXCLUIDO'";

		try (Connection connection = Db.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
			preparedStatement.setString(1, applicantName);
			preparedStatement.setString(2, applicantContact);
			preparedStatement.setString(3, inputChannel);
			preparedStatement.setString(4, department);
			preparedStatement.setString(5, location);
			preparedStatement.setString(6, category);
			preparedStatement.setString(7, priority);
			preparedStatement.setString(8, description);
			preparedStatement.setString(9, status);
			preparedStatement.setString(10, status);
			preparedStatement.setLong(11, id);
			return preparedStatement.executeUpdate();
		}
	}

	public int softDelete(long id) throws Exception {
		String sql = "update chamado "
				+ "set status = 'EXCLUIDO', fechado_em = coalesce(fechado_em, now()) "
				+ "where id = ? and coalesce(status, '') <> 'EXCLUIDO'";
		try (Connection connection = Db.getConnection();
				PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
			preparedStatement.setLong(1, id);
			return preparedStatement.executeUpdate();
		}
	}

	private Ticket mapTicketBase(ResultSet resultSet) throws Exception {
		Ticket ticket = new Ticket();
		ticket.setId(resultSet.getLong("id"));
		ticket.setTitle(resultSet.getString("codigo"));
		ticket.setDescription(resultSet.getString("descricao"));
		ticket.setStatus(resultSet.getString("status"));
		ticket.setPriority(resultSet.getString("prioridade"));
		ticket.setCategory(resultSet.getString("categoria"));
		ticket.setCreatedAt(resultSet.getTimestamp("aberto_em"));
		ticket.setClosedAt(resultSet.getTimestamp("fechado_em"));
		return ticket;
	}

	public int insert(int openByUserId, String applicantName, 
						String applicantContact, String inputChannel, 
						String department, String location, 
						String category, String priority, 
						String description) throws Exception{
	     String sql =
	             "insert into chamado (" +
	             "  aberto_por_usuario_id, solicitante_nome, solicitante_contato, canal_entrada, setor, local, " +
	             "  categoria, prioridade, status, descricao" +
	             ") values (?, ?, ?, ?, ?, ?, ?, ?, 'ABERTO', ?) " +
	             "returning id";
	
	     try(Connection connection = Db.getConnection();
	    	PreparedStatement prepareStatement = connection.prepareStatement(sql)){
	    	 prepareStatement.setInt(1, openByUserId);
	    	 prepareStatement.setString(2, applicantName);
	    	 prepareStatement.setString(3, applicantContact);
	    	 prepareStatement.setString(4, inputChannel);
	    	 prepareStatement.setString(5, department);
	    	 prepareStatement.setString(6, location);
	    	 prepareStatement.setString(7, category);
	    	 prepareStatement.setString(8, priority);
	    	 prepareStatement.setString(9, description);
	    	 
	    	 try(ResultSet resultSet = prepareStatement.executeQuery()){
	    		 resultSet.next();
	    		 return resultSet.getInt(1);
	    	 }
	     }
	}
}
