package br.com.thorncrown.dao;

import br.com.thorncrown.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ConfiguracaoDAO {
    public String obterCepOrigemFabrica() throws SQLException {
        String sql = "SELECT cep_origem FROM configuracoes_loja WHERE id_config = 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getString("cep_origem");
            }
            return "";
        }
    }

    public void atualizarCepOrigemFabrica(String cepOrigem, String endereco, int idFuncionario) throws SQLException {
        String sql = "UPDATE configuracoes_loja SET cep_origem = ?, endereco_origem = ?, atualizado_por = ? WHERE id_config = 1";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, cepOrigem);
            ps.setString(2, endereco);
            ps.setInt(3, idFuncionario);
            ps.executeUpdate();
        }
    }
}
