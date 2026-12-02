package br.com.thorncrown.view;

import br.com.thorncrown.model.Funcionario;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TelaPrincipal extends JFrame {
    public TelaPrincipal(Funcionario operador) {
        setTitle("Thorn Crown — Painel Principal (" + operador.getNome() + ")");
        setSize(960, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel nav = new JPanel(new GridLayout(1, 3, 12, 12));
        nav.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JButton btnProdutos = new JButton("Produtos & Estoque");
        JButton btnVendas = new JButton("Nova Venda & Frete (CEP Fábrica)");
        JButton btnPedidos = new JButton("Pedidos, Rastreio & Avise-me");

        btnProdutos.addActionListener(e -> new TelaProdutosEstoque(operador).setVisible(true));
        btnVendas.addActionListener(e -> new TelaVendasFrete(operador).setVisible(true));
        btnPedidos.addActionListener(e -> new TelaPedidosAlertas().setVisible(true));

        nav.add(btnProdutos);
        nav.add(btnVendas);
        nav.add(btnPedidos);

        add(new JLabel("  Operador logado: " + operador.getNome() + " (" + operador.getNivelAcesso() + ")"), BorderLayout.NORTH);
        add(nav, BorderLayout.CENTER);
    }
}
