package br.com.thorncrown.view;

import br.com.thorncrown.dao.ConfiguracaoDAO;
import br.com.thorncrown.model.Funcionario;
import br.com.thorncrown.util.FreteService;
import java.awt.GridLayout;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class TelaVendasFrete extends JFrame {
    public TelaVendasFrete(Funcionario operador) {
        setTitle("Thorn Crown — Registro de Venda e Cálculo de Frete (CEP Fábrica)");
        setSize(640, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        JTextField txtCepDestino = new JTextField("01310-100");
        JTextField txtQtd = new JTextField("1");
        JButton btnCalcular = new JButton("Calcular Frete pela Fábrica");

        panel.add(new JLabel("CEP de Destino:"));
        panel.add(txtCepDestino);
        panel.add(new JLabel("Quantidade de Peças:"));
        panel.add(txtQtd);
        panel.add(new JLabel("Responsável: " + operador.getNome()));
        panel.add(btnCalcular);

        btnCalcular.addActionListener(e -> {
            try {
                String cepFabrica = new ConfiguracaoDAO().obterCepOrigemFabrica();
                Map<String, FreteService.Cotacao> opcoes = new FreteService().calcular(
                    cepFabrica,
                    txtCepDestino.getText().trim(),
                    Integer.parseInt(txtQtd.getText().trim())
                );
                StringBuilder sb = new StringBuilder("Origem Fábrica: " + cepFabrica + "\n\n");
                for (FreteService.Cotacao c : opcoes.values()) {
                    sb.append(c.modalidade).append(": R$ ").append(c.valor)
                      .append(" (").append(c.prazoDiasUteis).append(" dias úteis)\n");
                }
                JOptionPane.showMessageDialog(this, sb.toString());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro no cálculo de frete: " + ex.getMessage());
            }
        });

        add(panel);
    }
}
