package ProjetoBiblioteca;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class RelatoriosVIEW extends JFrame {

    public RelatoriosVIEW() {
        setTitle("Sistema Biblioteca - Relatórios");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        setLayout(new GridLayout(6, 1, 10, 10));
        getContentPane().setBackground(new Color(245, 247, 250));

        JLabel lblTitulo = new JLabel("Relatórios", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(30, 58, 138));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        add(lblTitulo);

        add(criarPainel("Relatório de Livros Cadastrados", "Total de livros: " + new LivroDAO().listar().size()));
add(criarPainel("Relatório de Usuários", "Total de usuários: " + new UsuarioDAO().listar().size()));
add(criarPainel("Relatório de Empréstimos Ativos", "Total de empréstimos: " + new EmprestimoDAO().listar().size()));
        add(criarPainel("Estatísticas Gerais", "Sistema funcionando com dados do banco de dados"));

        JButton btnVoltar = new JButton("Voltar");
        btnVoltar.addActionListener(e -> {
            new InicioVIEW().setVisible(true);
            dispose();
        });
        add(btnVoltar);
    }

    private JPanel criarPainel(String titulo, String descricao) {
        JPanel painel = new JPanel(new GridLayout(2, 1));
        painel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
        lblTitulo.setForeground(new Color(30, 58, 138));

        JLabel lblDescricao = new JLabel(descricao);
        lblDescricao.setFont(new Font("Arial", Font.PLAIN, 14));

        painel.add(lblTitulo);
        painel.add(lblDescricao);

        return painel;
    }
}