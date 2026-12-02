package br.com.thorncrown.dao;

import br.com.thorncrown.model.AlertaEstoque;
import br.com.thorncrown.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AlertaEstoqueDAO {
    public List<AlertaEstoque> listarAlertas() throws SQLException {
        String sql = "SELECT a.id_alerta, a.id_produto, p.titulo, a.email_interessado, a.tamanho_desejado, a.status_alerta " +
                     "FROM alertas_estoque a JOIN produtos p ON p.id_produto = a.id_produto ORDER BY a.criado_em DESC";
        List<AlertaEstoque> lista = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                AlertaEstoque a = new AlertaEstoque();
                a.setIdAlerta(rs.getInt("id_alerta"));
                a.setIdProduto(rs.getInt("id_produto"));
                a.setTituloProduto(rs.getString("titulo"));
                a.setEmailInteressado(rs.getString("email_interessado"));
                a.setTamanhoDesejado(rs.getString("tamanho_desejado"));
                a.setStatusAlerta(rs.getString("status_alerta"));
                lista.add(a);
            }
        }
        return lista;
    }
}
