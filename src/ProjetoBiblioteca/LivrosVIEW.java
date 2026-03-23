package ProjetoBiblioteca;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class LivrosVIEW extends JFrame {

    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtAno;
    private JCheckBox chkDisponivel;

    public LivrosVIEW() {
        setTitle("Sistema Biblioteca - Cadastro de Livros");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Cadastro de Livros", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(30, 58, 138));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(8, 1, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(30, 80, 30, 80));
        form.setBackground(new Color(245, 247, 250));

        form.add(new JLabel("Título do livro"));
        txtTitulo = new JTextField();
        form.add(txtTitulo);

        form.add(new JLabel("Autor"));
        txtAutor = new JTextField();
        form.add(txtAutor);

        form.add(new JLabel("Ano de publicação"));
        txtAno = new JTextField();
        form.add(txtAno);

        chkDisponivel = new JCheckBox("Disponível");
        chkDisponivel.setBackground(new Color(245, 247, 250));
        form.add(chkDisponivel);

        add(form, BorderLayout.CENTER);

        JPanel botoes = new JPanel();
        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancelar = new JButton("Cancelar");
        JButton btnVoltar = new JButton("Voltar");

        btnSalvar.addActionListener(e -> salvarLivro());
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

    private void salvarLivro() {
        if (txtTitulo.getText().trim().isEmpty() || txtAutor.getText().trim().isEmpty() || txtAno.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
            return;
        }

        int ano;

        try {
            ano = Integer.parseInt(txtAno.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ano inválido.");
            return;
        }

       Livro livro = new Livro(0, txtTitulo.getText().trim(), txtAutor.getText().trim(), ano, chkDisponivel.isSelected());
new LivroDAO().salvar(livro);

        JOptionPane.showMessageDialog(this, "Livro cadastrado com sucesso!");
        limparCampos();
    }

    private void limparCampos() {
        txtTitulo.setText("");
        txtAutor.setText("");
        txtAno.setText("");
        chkDisponivel.setSelected(false);
    }
}