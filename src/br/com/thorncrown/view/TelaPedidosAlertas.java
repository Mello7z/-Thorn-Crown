package br.com.thorncrown.view;

import br.com.thorncrown.dao.AlertaEstoqueDAO;
import br.com.thorncrown.model.AlertaEstoque;
import java.awt.BorderLayout;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class TelaPedidosAlertas extends JFrame {
    public TelaPedidosAlertas() {
        setTitle("Thorn Crown — Pedidos, Rastreamento e Alertas Avise-me");
        setSize(700, 420);
        setLocationRelativeTo(null);

        JTextArea area = new JTextArea();
        area.setEditable(false);
        try {
            List<AlertaEstoque> alertas = new AlertaEstoqueDAO().listarAlertas();
            StringBuilder sb = new StringBuilder("=== ALERTAS DE ESTOQUE (AVISE-ME) ===\n");
            for (AlertaEstoque a : alertas) {
                sb.append(a.getTituloProduto()).append(" | Tam: ").append(a.getTamanhoDesejado())
                  .append(" | ").append(a.getEmailInteressado())
                  .append(" | Status: ").append(a.getStatusAlerta()).append("\n");
            }
            area.setText(sb.toString());
        } catch (Exception ex) {
            area.setText("Conecte ao banco db_thorn_crown para carregar alertas: " + ex.getMessage());
        }
        add(new JScrollPane(area), BorderLayout.CENTER);
    }
}
