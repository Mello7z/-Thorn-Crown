package br.com.thorncrown.dao;

import br.com.thorncrown.model.Pedido;
import br.com.thorncrown.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PedidoDAO {
    public int registrarPedido(Pedido pedido, int idVariante, int quantidade) throws SQLException {
        String baixaEstoque = "UPDATE produto_variantes SET quantidade_estoque = quantidade_estoque - ?, disponivel = (quantidade_estoque - ?) > 0 " +
                              "WHERE id_variante = ? AND quantidade_estoque >= ?";
        String insertPedido = "INSERT INTO pedidos (codigo_nsu, id_cliente, id_funcionario, status_pedido, modalidade_frete, subtotal, desconto, valor_frete, valor_total) " +
                              "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        String insertLog = "INSERT INTO logs_auditoria (id_funcionario, acao, entidade_afetada, detalhes) VALUES (?, 'CRIAR_PEDIDO', 'pedidos', ?)";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement ps = conn.prepareStatement(baixaEstoque)) {
                    ps.setInt(1, quantidade);
                    ps.setInt(2, quantidade);
                    ps.setInt(3, idVariante);
                    ps.setInt(4, quantidade);
                    if (ps.executeUpdate() == 0) {
                        throw new SQLException("Estoque insuficiente para concluir o pedido.");
                    }
                }
                int idGerado = 0;
                try (PreparedStatement ps = conn.prepareStatement(insertPedido, Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, pedido.getCodigoNsu());
                    ps.setInt(2, pedido.getIdCliente());
                    ps.setInt(3, pedido.getIdFuncionario());
                    ps.setString(4, pedido.getStatusPedido());
                    ps.setString(5, pedido.getModalidadeFrete());
                    ps.setBigDecimal(6, pedido.getSubtotal());
                    ps.setBigDecimal(7, pedido.getDesconto());
                    ps.setBigDecimal(8, pedido.getValorFrete());
                    ps.setBigDecimal(9, pedido.getValorTotal());
                    ps.executeUpdate();
                    try (ResultSet rs = ps.getGeneratedKeys()) {
                        if (rs.next()) idGerado = rs.getInt(1);
                    }
                }
                try (PreparedStatement ps = conn.prepareStatement(insertLog)) {
                    ps.setInt(1, pedido.getIdFuncionario());
                    ps.setString(2, "Pedido registrado NSU: " + pedido.getCodigoNsu());
                    ps.executeUpdate();
                }
                conn.commit();
                return idGerado;
            } catch (SQLException ex) {
                conn.rollback();
                throw ex;
            }
        }
    }
}
