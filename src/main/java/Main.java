import service.ViaCepService;
import service.Endereco;
import util.DatabaseConnection;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao Sistema Biblioteca CRUD!");

        // Testar a conexão com o banco
        System.out.println("\n[1] Testando a conexão com o banco de dados...");
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("-> Conexão estabelecida com sucesso!");
        } else {
            System.out.println("-> Falha ao conectar no banco de dados. Verifique o arquivo .env e se o banco 'biblioteca' existe.");
        }

        // Testar a API do ViaCEP
        System.out.println("\n[2] Testando a integração com o ViaCEP para o CEP 01001-000...");
        Endereco endereco = ViaCepService.buscarCep("01001000");
        if (endereco != null) {
            System.out.println("-> CEP encontrado! Localidade: " + endereco.getLocalidade() + " - " + endereco.getUf());
        } else {
            System.out.println("-> Falha ao buscar o CEP na API.");
        }
    }
}
