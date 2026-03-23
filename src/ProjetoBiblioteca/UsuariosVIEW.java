package ProjetoBiblioteca;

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
import javax.swing.JTextField;

public class UsuariosVIEW extends JFrame {

    private JTextField txtNome;
    private JTextField txtCpf;
    private JTextField txtTelefone;

    public UsuariosVIEW() {
        setTitle("Sistema Biblioteca - Cadastro de Usuários");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Cadastro de Usuários", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(30, 58, 138));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(6, 1, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));
        form.setBackground(new Color(245, 247, 250));

        form.add(new JLabel("Nome"));
        txtNome = new JTextField();
        form.add(txtNome);

        form.add(new JLabel("CPF"));
        txtCpf = new JTextField();
        form.add(txtCpf);

        form.add(new JLabel("Telefone"));
        txtTelefone = new JTextField();
        form.add(txtTelefone);

        add(form, BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancelar = new JButton("Cancelar");
        JButton btnVoltar = new JButton("Voltar");

        btnSalvar.addActionListener(e -> salvarUsuario());
        btnCancelar.addActionListener(e -> limparCampos());
        btnVoltar.addActionListener(e -> {
            new InicioVIEW().setVisible(true);
            dispose();
        });

        botoes.add(btnSalvar);
        botoes.add(btnCancelar);
        botoes.add(btnVoltar);

        add(botoes, BorderLayout.SOUTH);
    }

    private void salvarUsuario() {
        if (txtNome.getText().trim().isEmpty() || txtCpf.getText().trim().isEmpty() || txtTelefone.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
            return;
        }

        Usuario usuario = new Usuario(0, txtNome.getText().trim(), txtCpf.getText().trim(), txtTelefone.getText().trim());
new UsuarioDAO().salvar(usuario);

        JOptionPane.showMessageDialog(this, "Usuário cadastrado com sucesso!");
        limparCampos();
    }

    private void limparCampos() {
        txtNome.setText("");
        txtCpf.setText("");
        txtTelefone.setText("");
    }
}