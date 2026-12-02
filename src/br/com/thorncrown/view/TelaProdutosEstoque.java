package br.com.thorncrown.view;

import br.com.thorncrown.dao.ProdutoDAO;
import br.com.thorncrown.model.Funcionario;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;

public class TelaProdutosEstoque extends JFrame {
    public TelaProdutosEstoque(Funcionario operador) {
        setTitle("Thorn Crown — Cadastro de Produtos, Drops e Estoque");
        setSize(680, 320);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        JTextField txtIdProduto = new JTextField("2");
        JTextField txtTamanho = new JTextField("G");
        JTextField txtQuantidade = new JTextField("25");
        JButton btnAtualizar = new JButton("Salvar Reposição & Notificar Avise-me");

        panel.add(new JLabel("ID do Produto:"));
        panel.add(txtIdProduto);
        panel.add(new JLabel("Tamanho (P/M/G/GG):"));
        panel.add(txtTamanho);
        panel.add(new JLabel("Nova Quantidade em Estoque:"));
        panel.add(txtQuantidade);
        panel.add(new JLabel("Operador: " + operador.getNome()));
        panel.add(btnAtualizar);

        btnAtualizar.addActionListener(e -> {
            try {
                int notificados = new ProdutoDAO().atualizarEstoqueComAlerta(
                    Integer.parseInt(txtIdProduto.getText().trim()),
                    txtTamanho.getText().trim(),
                    Integer.parseInt(txtQuantidade.getText().trim())
                );
                JOptionPane.showMessageDialog(this, "Estoque salvo! Clientes notificados na lista Avise-me: " + notificados);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
            }
        });

        add(panel);
    }
}
