package br.com.thorncrown.dao;

import br.com.thorncrown.model.Funcionario;
import br.com.thorncrown.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class FuncionarioDAO {
    public Funcionario autenticar(String login, String senha) throws SQLException {
        String sql = "SELECT id_funcionario, nome, email, login, cargo, nivel_acesso, ativo " +
                     "FROM funcionarios WHERE login = ? AND senha_hash = ? AND ativo = TRUE";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, senha);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("id_funcionario"));
                f.setNome(rs.getString("nome"));
                f.setEmail(rs.getString("email"));
                f.setLogin(rs.getString("login"));
                f.setCargo(rs.getString("cargo"));
                f.setNivelAcesso(rs.getString("nivel_acesso"));
                f.setAtivo(rs.getBoolean("ativo"));
                return f;
            }
        }
    }
}
