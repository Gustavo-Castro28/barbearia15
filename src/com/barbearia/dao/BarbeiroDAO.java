package com.barbearia.dao;

import com.barbearia.Barbeiro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BarbeiroDAO {

    public Barbeiro inserir(Barbeiro b) {
        String sql = "INSERT INTO barbeiro (nome) VALUES (?)";
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, b.getNome());
            stmt.executeUpdate();

            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    b.setId(keys.getInt(1));
                }
            }
            return b;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir barbeiro: " + e.getMessage(), e);
        }
    }

    public List<Barbeiro> listar() {
        String sql = "SELECT id, nome FROM barbeiro ORDER BY nome";
        List<Barbeiro> lista = new ArrayList<>();
        try (Connection conn = Conexao.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Barbeiro b = new Barbeiro();
                b.setId(rs.getInt("id"));
                b.setNome(rs.getString("nome"));
                lista.add(b);
            }
            return lista;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar barbeiros: " + e.getMessage(), e);
        }
    }
}
