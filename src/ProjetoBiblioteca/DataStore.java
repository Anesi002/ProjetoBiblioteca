package ProjetoBiblioteca;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<Livro> livros = new ArrayList<>();
    public static List<Usuario> usuarios = new ArrayList<>();
    public static List<Emprestimo> emprestimos = new ArrayList<>();

    static {
        livros.add(new Livro(1, "Dom Casmurro", "Machado de Assis", 1899, true));
        livros.add(new Livro(2, "Memórias Póstumas", "Machado de Assis", 1881, true));
        livros.add(new Livro(3, "O Cortiço", "Aluísio Azevedo", 1890, false));

        usuarios.add(new Usuario(1, "João da Silva", "123.456.789-00", "(54) 99999-9999"));
        usuarios.add(new Usuario(2, "Maria Santos", "987.654.321-00", "(54) 98888-8888"));
        usuarios.add(new Usuario(3, "Pedro Oliveira", "111.222.333-44", "(54) 97777-7777"));

        emprestimos.add(new Emprestimo(1, "15/03/2026", "22/03/2026", livros.get(0), usuarios.get(0)));
        emprestimos.add(new Emprestimo(2, "18/03/2026", "25/03/2026", livros.get(1), usuarios.get(1)));
        emprestimos.add(new Emprestimo(3, "10/03/2026", "17/03/2026", livros.get(2), usuarios.get(2)));
    }
}