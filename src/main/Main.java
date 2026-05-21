import dao.AutorDAO;
import dao.LivroDAO;
import model.Autor;
import model.Livro;
import service.Endereco;
import service.ViaCepService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AutorDAO autorDAO = new AutorDAO();
        LivroDAO livroDAO = new LivroDAO();

        int opcao;

        do {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar Autor");
            System.out.println("2 - Listar Autores");
            System.out.println("3 - Deletar Autor");
            System.out.println("4 - Cadastrar Livro");
            System.out.println("5 - Listar Livros");
            System.out.println("6 - Deletar Livro");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch(opcao) {

                case 1:

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("CEP: ");
                    String cep = sc.nextLine();

                    Endereco endereco =
                            ViaCepService.buscarCep(cep);

                    Autor autor = new Autor(
                            nome,
                            cep,
                            endereco.getLocalidade(),
                            endereco.getUf()
                    );

                    autorDAO.criar(autor);

                    break;

                case 2:

                    autorDAO.listar();

                    break;

                case 3:

                    System.out.print("ID do autor: ");
                    int idAutor = sc.nextInt();

                    autorDAO.deletar(idAutor);

                    break;

                case 4:

                    System.out.print("Título: ");
                    String titulo = sc.nextLine();

                    System.out.print("Ano: ");
                    int ano = sc.nextInt();

                    System.out.print("ID do autor: ");
                    int autorId = sc.nextInt();

                    Livro livro =
                            new Livro(titulo, ano, autorId);

                    livroDAO.criar(livro);

                    break;

                case 5:

                    livroDAO.listar();

                    break;

                case 6:

                    System.out.print("ID do livro: ");
                    int idLivro = sc.nextInt();

                    livroDAO.deletar(idLivro);

                    break;

                case 0:

                    System.out.println("Encerrando...");

                    break;

                default:

                    System.out.println("Opção inválida!");
            }

        } while(opcao != 0);
    }
}