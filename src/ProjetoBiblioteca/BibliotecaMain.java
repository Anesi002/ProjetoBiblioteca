package ProjetoBiblioteca;

public class BibliotecaMain {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginVIEW().setVisible(true);
        });
    }
}