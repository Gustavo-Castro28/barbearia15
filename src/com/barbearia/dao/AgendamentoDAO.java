package com.barbearia.dao;

import com.barbearia.Agendamento;
import com.barbearia.Cliente;
import com.barbearia.Barbeiro;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AgendamentoDAO {

    public Agendamento inserir(Agendamento a) {
        String sql = "INSERT INTO agendamento (cliente_id, barbeiro_id, horario) VALUES (?, ?, ?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setInt(1, a.getCliente().getId());
            stmt.setInt(2, a.getBarbeiro().getId());
            stmt.setTimestamp(3, Timestamp.valueOf(a.getHorario()));
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    a.setId(keys.getInt(1));
                }
            }
            return a;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir agendamento: " + e.getMessage(), e);
        }
    }

    public List<Agendamento> listar() {
        String sql = "SELECT a.id, a.horario, c.id AS cid, c.nome AS cnome, c.telefone, b.id AS bid, b.nome AS bnome " +
                     "FROM agendamento a " +
                     "JOIN cliente c ON a.cliente_id = c.id " +
                     "JOIN barbeiro b ON a.barbeiro_id = b.id " +
                     "ORDER BY a.horario";
        List<Agendamento> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cliente c = new Cliente();
                c.setId(rs.getInt("cid"));
                c.setNome(rs.getString("cnome"));
                c.setTelefone(rs.getString("telefone"));

                Barbeiro b = new Barbeiro();
                b.setId(rs.getInt("bid"));
                b.setNome(rs.getString("bnome"));

                Agendamento ag = new Agendamento();
                ag.setId(rs.getInt("id"));
                ag.setCliente(c);
                ag.setBarbeiro(b);
                ag.setHorario(rs.getTimestamp("horario").toLocalDateTime());

                lista.add(ag);
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar agendamentos: " + e.getMessage(), e);
        }
    }
}
