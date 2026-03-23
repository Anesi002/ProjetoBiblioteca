package ProjetoBiblioteca;

import ProjetoBiblioteca.EmprestimosVIEW;
import ProjetoBiblioteca.LivrosVIEW;
import ProjetoBiblioteca.RelatoriosVIEW;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class InicioVIEW extends JFrame {

    public InicioVIEW() {
        setTitle("Sistema Biblioteca - Início");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        JPanel topo = new JPanel();
        topo.setBackground(Color.WHITE);
        topo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        JLabel lblTitulo = new JLabel("Bem-vindo ao Sistema Biblioteca");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setForeground(new Color(30, 58, 138));
        topo.add(lblTitulo);
        add(topo, BorderLayout.NORTH);

        JPanel menu = new JPanel(new GridLayout(6, 1, 10, 10));
        menu.setBackground(new Color(30, 58, 138));
        menu.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton btnInicio = criarBotao("Início");
        JButton btnLivros = criarBotao("Livros");
        JButton btnUsuarios = criarBotao("Usuários");
        JButton btnEmprestimos = criarBotao("Empréstimos");
        JButton btnRelatorios = criarBotao("Relatórios");
        JButton btnSair = criarBotao("Sair");

        btnInicio.addActionListener(e -> {});
        btnLivros.addActionListener(e -> {
            new LivrosVIEW().setVisible(true);
            dispose();
        });
        btnUsuarios.addActionListener(e -> {
            new UsuariosVIEW().setVisible(true);
            dispose();
        });
        btnEmprestimos.addActionListener(e -> {
            new EmprestimosVIEW().setVisible(true);
            dispose();
        });
        btnRelatorios.addActionListener(e -> {
            new RelatoriosVIEW().setVisible(true);
            dispose();
        });
        btnSair.addActionListener(e -> System.exit(0));

        menu.add(btnInicio);
        menu.add(btnLivros);
        menu.add(btnUsuarios);
        menu.add(btnEmprestimos);
        menu.add(btnRelatorios);
        menu.add(btnSair);

        add(menu, BorderLayout.WEST);

        JPanel centro = new JPanel(new GridLayout(2, 2, 20, 20));
        centro.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        centro.setBackground(new Color(245, 247, 250));

        centro.add(criarCard("Cadastrar Livro", "Adicione novos livros ao acervo"));
        centro.add(criarCard("Cadastrar Usuário", "Registre novos usuários no sistema"));
        centro.add(criarCard("Registrar Empréstimo", "Faça o controle de empréstimos"));
        centro.add(criarCard("Consultar Dados", "Visualize relatórios e estatísticas"));

        add(centro, BorderLayout.CENTER);
    }

    private JButton criarBotao(String texto) {
        JButton btn = new JButton(texto);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(59, 130, 246));
        btn.setForeground(Color.WHITE);
        return btn;
    }

    private JPanel criarCard(String titulo, String subtitulo) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(30, 58, 138));

        JLabel lblSubtitulo = new JLabel(subtitulo);
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 14));

        card.add(lblTitulo, BorderLayout.NORTH);
        card.add(lblSubtitulo, BorderLayout.CENTER);

        return card;
    }
}