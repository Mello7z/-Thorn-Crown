package br.com.thorncrown.view;

import br.com.thorncrown.dao.FuncionarioDAO;
import br.com.thorncrown.model.Funcionario;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class TelaLogin extends JFrame {
    private final JTextField txtLogin = new JTextField("renan.emanoel");
    private final JPasswordField txtSenha = new JPasswordField();

    public TelaLogin() {
        setTitle("Thorn Crown — Autenticação Administrativa (Java + SQL)");
        setSize(480, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel header = new JPanel();
        header.setBackground(new Color(21, 96, 130));
        JLabel title = new JLabel("THORN CROWN — ACESSO ADMINISTRATIVO");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.add(title);

        JPanel form = new JPanel(new GridLayout(5, 1, 8, 8));
        form.setBorder(BorderFactory.createEmptyBorder(20, 28, 20, 28));
        form.add(new JLabel("Usuário (login):"));
        form.add(txtLogin);
        form.add(new JLabel("Senha:"));
        form.add(txtSenha);

        JButton btnEntrar = new JButton("ENTRAR NO SISTEMA");
        btnEntrar.setBackground(new Color(15, 23, 42));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.addActionListener(e -> autenticar());
        form.add(btnEntrar);

        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
    }

    private void autenticar() {
        try {
            Funcionario f = new FuncionarioDAO().autenticar(txtLogin.getText().trim(), new String(txtSenha.getPassword()));
            if (f == null) {
                JOptionPane.showMessageDialog(this, "Credenciais inválidas.", "Acesso negado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            dispose();
            new TelaPrincipal(f).setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao conectar ao banco SQL: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}
