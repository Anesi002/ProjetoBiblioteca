package ProjetoBiblioteca;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class LoginVIEW extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtSenha;
    private JButton btnEntrar;

    public LoginVIEW() {
        setTitle("Sistema Biblioteca - Login");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        getContentPane().setBackground(new Color(240, 242, 245));
        setLayout(new GridBagLayout());

        JPanel painel = new JPanel(new GridBagLayout());
        painel.setBackground(Color.WHITE);
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(210, 210, 210)),
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        ));

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;

        JLabel lblTitulo = new JLabel("Sistema Biblioteca", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(30, 58, 138));
        painel.add(lblTitulo, c);

        c.gridy++;
        JLabel lblSub = new JLabel("Acesso ao sistema", SwingConstants.CENTER);
        lblSub.setFont(new Font("Arial", Font.PLAIN, 16));
        painel.add(lblSub, c);

        c.gridwidth = 1;
        c.gridy++;
        JLabel lblUsuario = new JLabel("Usuário");
        painel.add(lblUsuario, c);

        c.gridy++;
        txtUsuario = new JTextField(20);
        painel.add(txtUsuario, c);

        c.gridy++;
        JLabel lblSenha = new JLabel("Senha");
        painel.add(lblSenha, c);

        c.gridy++;
        txtSenha = new JPasswordField(20);
        painel.add(txtSenha, c);

        c.gridy++;
        btnEntrar = new JButton("Entrar");
        btnEntrar.setBackground(new Color(37, 99, 235));
        btnEntrar.setForeground(Color.WHITE);
        btnEntrar.setFocusPainted(false);
        btnEntrar.addActionListener(e -> entrar());
        painel.add(btnEntrar, c);

        add(painel);
    }

    private void entrar() {
        if (txtUsuario.getText().trim().isEmpty() || String.valueOf(txtSenha.getPassword()).trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha usuário e senha.");
            return;
        }

        new InicioVIEW().setVisible(true);
        dispose();
    }
}