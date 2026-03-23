package ProjetoBiblioteca;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JFormattedTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;

public class EmprestimosVIEW extends JFrame {

    private JComboBox<Livro> cmbLivro;
    private JComboBox<Usuario> cmbUsuario;
    private JFormattedTextField txtDataEmprestimo;
    private JFormattedTextField txtDataDevolucao;
    private JTable tabela;
    private DefaultTableModel modelo;

    public EmprestimosVIEW() {
        setTitle("Sistema Biblioteca - Registro de Empréstimos");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
        carregarCombos();
        carregarTabela();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        JLabel lblTitulo = new JLabel("Registro de Empréstimos", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(30, 58, 138));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(8, 1, 10, 10));
        form.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));
        form.setBackground(new Color(245, 247, 250));

        form.add(new JLabel("Livro"));
        cmbLivro = new JComboBox<>();
        form.add(cmbLivro);

        form.add(new JLabel("Usuário"));
        cmbUsuario = new JComboBox<>();
        form.add(cmbUsuario);

        form.add(new JLabel("Data de empréstimo"));
        txtDataEmprestimo = criarCampoData();
        form.add(txtDataEmprestimo);

        form.add(new JLabel("Data de devolução"));
        txtDataDevolucao = criarCampoData();
        form.add(txtDataDevolucao);

        add(form, BorderLayout.CENTER);

        modelo = new DefaultTableModel(
                new Object[]{"Livro", "Usuário", "Data empréstimo", "Data devolução"}, 0
        );
        tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBorder(BorderFactory.createTitledBorder("Empréstimos Recentes"));
        add(scroll, BorderLayout.SOUTH);

        JPanel botoes = new JPanel();
        JButton btnRegistrar = new JButton("Registrar Empréstimo");
        JButton btnLimpar = new JButton("Limpar");
        JButton btnVoltar = new JButton("Voltar");

        btnRegistrar.addActionListener(e -> registrarEmprestimo());
        btnLimpar.addActionListener(e -> limparCampos());
        btnVoltar.addActionListener(e -> {
            new InicioVIEW().setVisible(true);
            dispose();
        });

        botoes.add(btnRegistrar);
        botoes.add(btnLimpar);
        botoes.add(btnVoltar);

        add(botoes, BorderLayout.PAGE_END);
    }

    private JFormattedTextField criarCampoData() {
        try {
            MaskFormatter mask = new MaskFormatter("##/##/####");
            mask.setPlaceholderCharacter('_');
            return new JFormattedTextField(mask);
        } catch (Exception e) {
            return new JFormattedTextField();
        }
    }

    private void carregarCombos() {
    cmbLivro.removeAllItems();
    for (Livro livro : new LivroDAO().listar()) {
        cmbLivro.addItem(livro);
    }

    cmbUsuario.removeAllItems();
    for (Usuario usuario : new UsuarioDAO().listar()) {
        cmbUsuario.addItem(usuario);
    }
}

    private void carregarTabela() {
    modelo.setRowCount(0);
    for (Emprestimo e : new EmprestimoDAO().listar()) {
        modelo.addRow(new Object[]{
            e.getLivro().getTitulo(),
            e.getUsuario().getNome(),
            e.getDataEmprestimo(),
            e.getDataDevolucao()
        });
    }
}

    private void registrarEmprestimo() {
        if (cmbLivro.getSelectedItem() == null || cmbUsuario.getSelectedItem() == null
                || txtDataEmprestimo.getText().contains("_")
                || txtDataDevolucao.getText().contains("_")) {

            JOptionPane.showMessageDialog(this, "Preencha todos os campos corretamente.");
            return;
        }

        Livro livro = (Livro) cmbLivro.getSelectedItem();
        Usuario usuario = (Usuario) cmbUsuario.getSelectedItem();

        Emprestimo emprestimo = new Emprestimo(
        0,
        txtDataEmprestimo.getText(),
        txtDataDevolucao.getText(),
        livro,
        usuario
);

new EmprestimoDAO().salvar(emprestimo);
carregarTabela();

        JOptionPane.showMessageDialog(this, "Empréstimo registrado com sucesso!");
        limparCampos();
    }

    private void limparCampos() {
        if (cmbLivro.getItemCount() > 0) cmbLivro.setSelectedIndex(0);
        if (cmbUsuario.getItemCount() > 0) cmbUsuario.setSelectedIndex(0);

        txtDataEmprestimo.setValue(null);
        txtDataDevolucao.setValue(null);
    }
}