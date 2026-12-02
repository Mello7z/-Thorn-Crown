package br.com.thorncrown.dao;

import br.com.thorncrown.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProdutoDAO {
    public List<String[]> listarResumoEstoque() throws SQLException {
        String sql = "SELECT p.id_produto, p.titulo, p.categoria, p.preco_base, v.tamanho, v.sku, v.quantidade_estoque " +
                     "FROM produtos p JOIN produto_variantes v ON v.id_produto = p.id_produto ORDER BY p.id_produto, v.id_variante";
        List<String[]> lista = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new String[]{
                    String.valueOf(rs.getInt("id_produto")),
                    rs.getString("sku"),
                    rs.getString("titulo"),
                    rs.getString("tamanho"),
                    rs.getBigDecimal("preco_base").toPlainString(),
                    String.valueOf(rs.getInt("quantidade_estoque"))
                });
            }
        }
        return lista;
    }

    public int atualizarEstoqueComAlerta(int idProduto, String tamanho, int novaQuantidade) throws SQLException {
        String selectOld = "SELECT quantidade_estoque FROM produto_variantes WHERE id_produto = ? AND tamanho = ?";
        String updateVar = "UPDATE produto_variantes SET quantidade_estoque = ?, disponivel = ? WHERE id_produto = ? AND tamanho = ?";
        String markAlerts = "UPDATE alertas_estoque SET status_alerta = 'NOTIFICADO' WHERE id_produto = ? AND (tamanho_desejado = ? OR tamanho_desejado IS NULL) AND status_alerta = 'PENDENTE'";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                int anterior = 0;
                try (PreparedStatement ps = conn.prepareStatement(selectOld)) {
                    ps.setInt(1, idProduto);
                    ps.setString(2, tamanho);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) anterior = rs.getInt("quantidade_estoque");
                    }
                }
                try (PreparedStatement ps = conn.prepareStatement(updateVar)) {
                    ps.setInt(1, novaQuantidade);
                    ps.setBoolean(2, novaQuantidade > 0);
                    ps.setInt(3, idProduto);
                    ps.setString(4, tamanho);
                    ps.executeUpdate();
                }
                int notificados = 0;
                if (anterior == 0 && novaQuantidade > 0) {
                    try (PreparedStatement ps = conn.prepareStatement(markAlerts)) {
                        ps.setInt(1, idProduto);
                        ps.setString(2, tamanho);
                        notificados = ps.executeUpdate();
                    }
                }
                conn.commit();
                return notificados;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }
        }
    }
}
