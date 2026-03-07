package biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import biblioteca.autor;
import biblioteca.emprestimos;
import biblioteca.livros;

public class biblioteca {
    public static void main(String[] args) {
        List<livros> livros = new ArrayList<>();
        List<autor> autores = new ArrayList<>();
        List<emprestimos> emprestimos = new ArrayList<>();


        livros.add(new livros(1, "O Senhor dos Anéis", "J.R.R. Tolkien", true, java.time.LocalDateTime.now(), java.time.LocalDateTime.now()));
        livros.add(new livros(2, "Harry Potter e a Pedra Filosofal", "J.K. Rowling", true, java.time.LocalDateTime.now(), java.time.LocalDateTime.now()));
        livros.add(new livros(3, "Harry Potter e a Câmara Secreta", "J.K. Rowling", true, java.time.LocalDateTime.now(), java.time.LocalDateTime.now()));
        livros.add(new livros(4, "Harry Potter e o Prisioneiro de Azkaban", "J.K. Rowling", true, java.time.LocalDateTime.now(), java.time.LocalDateTime.now()));
        livros.add(new livros(5, "Harry Potter e o Cálice de Fogo", "J.K. Rowling", true, java.time.LocalDateTime.now(), java.time.LocalDateTime.now()));
        livros.add(new livros(6, "Harry Potter e a Ordem da Fênix", "J.K. Rowling", true, java.time.LocalDateTime.now(), java.time.LocalDateTime.now()));
        livros.add(new livros(7, "Harry Potter e o Enigma do Príncipe", "J.K. Rowling", true, java.time.LocalDateTime.now(), java.time.LocalDateTime.now()));
        livros.add(new livros(8, "Harry Potter e as Relíquias da Morte", "J.K. Rowling", true, java.time.LocalDateTime.now(), java.time.LocalDateTime.now()));
        livros.add(new livros(9, "O Hobbit", "J.R.R. Tolkien", true, java.time.LocalDateTime.now(), java.time.LocalDateTime.now()));
        autores.add(new autor(1, "J.R.R. Tolkien", java.time.LocalDate.of(1892, 1, 3)));
        autores.add(new autor(2, "J.K. Rowling", java.time.LocalDate.of(1965, 7, 31)));
        autores.add(new autor(3, "George R.R. Martin", java.time.LocalDate.of(1948, 9, 20)));
        autores.add(new autor(4, "Isaac Asimov", java.time.LocalDate.of(1920, 1, 2)));
        autores.add(new autor(5, "Arthur C. Clarke", java.time.LocalDate.of(1917, 12, 16)));
        autores.add(new autor(6, "H.P. Lovecraft", java.time.LocalDate.of(1890, 8, 20)));
        autores.add(new autor(7, "Edgar Allan Poe", java.time.LocalDate.of(1809, 1, 19)));

        Scanner scanner = new Scanner(System.in);
        int opcao;

        System.out.println("----->>Seja Bem vindo a Biblioteca!<<-----");        
        do {
          System.out.println("\nEscolha uma opção para continuar...");
          System.out.println("1 - Listar livros disponíveis");
          System.out.println("2 - Realizar empréstimo");
          System.out.println("3 - Listar Empréstimos realizados");                              
          System.out.println("0 - Sair");                              
          
          opcao = scanner.nextInt();
          switch (opcao) {
            case 1:
                listarLivrosDisponiveis(livros);
                break;
            case 2:
                realizarEmprestimo(scanner, livros, emprestimos);
                break;
            case 3:
                listarEmprestimos(emprestimos);
                break;
            case 0:
                System.out.println("Obrigado por visitar a Biblioteca! Volte Sempre!");    
                break;
            default:
                System.out.println("Opção inválida! Por favor, escolha uma opção válida.");
                break;
          }
        } while (opcao != 0);
        scanner.close();
    }

    public static void listarLivrosDisponiveis(List<livros> livros) {
        System.out.println("----->>Livros Disponíveis<<-----");
        for (livros livro : livros) {
            if (livro.isDisponivel()) {
                System.out.println("ID: " + livro.getId() + " - Título: " + livro.getTitulo() + " - Autor: " + livro.getAutor());
            }
        }
    }

    public static void realizarEmprestimo(Scanner scanner, List<livros> livros, List<emprestimos> emprestimos) {
        System.out.println("----->>Realizar Empréstimo<<-----");
        System.out.print("Digite o ID do livro que deseja emprestar: ");
        int idLivro = scanner.nextInt();
        scanner.nextLine(); // Consumir a quebra de linha
        livros livroSelecionado = null;
        for (livros livro : livros) {
            if (livro.getId() == idLivro && livro.isDisponivel()) {
                livroSelecionado = livro;
                break;
            }
        }
        if (livroSelecionado != null) {
            System.out.print("Digite o nome do cliente: ");
            String nomeCliente = scanner.nextLine();
            emprestimos.add(new emprestimos(emprestimos.size() + 1, livroSelecionado, nomeCliente, java.time.LocalDateTime.now(), null));
            livroSelecionado.setDisponivel(false);
            System.out.println("Empréstimo realizado com sucesso!");
        } else {
            System.out.println("Livro não encontrado ou indisponível para empréstimo.");
        }
    }

    public static void listarEmprestimos(List<emprestimos> emprestimos) {
        System.out.println("----->>Empréstimos Realizados<<-----");
        for (emprestimos emprestimo : emprestimos) {
            System.out.println("ID: " + emprestimo.getId() + " - Livro: " + emprestimo.getLivro().getTitulo() + " - Cliente: " + emprestimo.getNomeCliente() + " - Data Empréstimo: " + emprestimo.getDataEmprestimo() + " - Data Devolução: " + (emprestimo.getDataDevolucao() != null ? emprestimo.getDataDevolucao() : "Não devolvido"));
        }
    }
}
