package org.example;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.example.dao.AluguelDAO;
import org.example.dao.ClienteDAO;
import org.example.dao.Conexao;
import org.example.dao.FilmeDAO;
import org.example.model.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner IZ = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        boolean sair = false;

        System.out.println("\n======= MENU ========\n" +
                "1. Cadastrar cliente\n" +
                "2. Cadastrar filme\n" +
                "3. Realizar aluguel\n" +
                "4. Devolver filme\n" +
                "5. Listar todos os clientes\n" +
                "6. Listar todos os filmes\n" +
                "7. Listar todos os aluguéis\n" +
                "8. Listar aluguéis pendentes\n" +
                "9. Listar filmes por cliente\n" +
                "10. Listar clientes por filme\n" +
                "0. Sair");
        int opcao = IZ.nextInt();
        IZ.nextLine();


        switch (opcao) {
            case 1: {
                cadastrarCliente();
                break;
            }
            case 2: {
                cadastrarFilme();
                break;
            }
            case 3: {
                alugarFilme();
                break;

            }
            case 4: {
                devolverFilme();
                break;
            }
            case 5: {
                ListarTodosClientes();
                break;
            }
            case 6: {
                ListarTodosFilmes();
                break;
            }
            case 7: {
                ListarTodosAlugueis();
            }
            case 8: {

            }
            /*case 9: {
                ListarFilmesClientes();

            }*/


            case 0: {
                sair = true;
                break;
            }
        }
        if (!sair) {
            inicio();
        }
    }


    public static void cadastrarCliente() {
        System.out.println("Digite o nome cliente: ");
        String nome = IZ.nextLine();

        System.out.println("Digite o email do cliente: ");
        String email = IZ.nextLine();

        Cliente cliente = new Cliente(nome, email);

        ClienteDAO cliDAO = new ClienteDAO();

        cliDAO.cadastrar(cliente);

    }

    public static void cadastrarFilme() {
        System.out.println("Digite o titulo do filme: ");
        String titulo = IZ.nextLine();

        System.out.println("Informe o genero do filme: ");
        String g = IZ.nextLine();

        System.out.println("Informe o ano de lançamento: ");
        int anoFilme = IZ.nextInt();

        Filme filme = new Filme(titulo, g, anoFilme);

        FilmeDAO fiDAO = new FilmeDAO();

        fiDAO.cadastrarFilme(filme);
    }

    private static void alugarFilme() {
        ClienteDAO cliDAO = new ClienteDAO();

        List<Cliente> clientes = cliDAO.listarCLientes();

        for (Cliente cliente : clientes) {
            System.out.println("ID: " + cliente.getId() + " || NOME: " + cliente.getNome() + " || EMAIL: " + cliente.getEmail());
        }
        System.out.println("Digite o id do cliente que ira fazer locação: ");
        int idCliente = IZ.nextInt();
        IZ.nextLine();

        FilmeDAO filmeDAO = new FilmeDAO();

        List<Filme> filmes = filmeDAO.listarFilmes();

        for (Filme filme : filmes) {
            System.out.printf("ID: " + filme.getId() + " || TÍTULO: " + filme.getTitulo() + " || GÊNERO: " + filme.getGenero() + "\n");
        }
        System.out.println("\n\nDigite o ID do filme que será alugado: ");
        int idFilme = IZ.nextInt();
        IZ.nextLine();


        LocalDate data = LocalDate.now();

        Aluguel aluguel = new Aluguel(idCliente, idFilme, data, null);
        AluguelDAO aluDAO = new AluguelDAO();

        aluDAO.cadastrarAluguel(aluguel);
    }

    private static void devolverFilme() {

        AluguelDAO aluDAO = new AluguelDAO();

        List<AluguelDevolucao> devolucoes = aluDAO.listarAlugueisDevolucoes();

        for (AluguelDevolucao devolucao : devolucoes) {
            System.out.println("id Aluguel: " + devolucao.getId() + "\nNome Filme: " + devolucao.getTituloFilme() + "\nCliente: " + devolucao.getClienteNome() + "\nData Aluguel " + devolucao.getAluguel() + "\n");
            System.out.println("----------------------------------------------------------------------------------------");

            System.out.println("Digite o id do Aluguel que deseja devolver: ");
            int idAluguel = IZ.nextInt();
            IZ.nextLine();


            aluDAO.registroDevo(idAluguel);
        }
    }

    public static void ListarTodosClientes() {
        ClienteDAO cliDAO = new ClienteDAO();
        List<Cliente> clientes = cliDAO.listarCLientes();

        if (clientes.isEmpty()) {
            System.out.println("Nenhum contato encontrado!");
        } else {
            for (Cliente c : clientes) {
                System.out.println("ID: " + c.getId());
                System.out.println("NOME: " + c.getNome());
                System.out.println("EMAIL: " + c.getEmail());
                System.out.println("-----------------------------------------");
            }
        }
    }

    public static void ListarTodosFilmes() {
        FilmeDAO fiDAO = new FilmeDAO();

        List<Filme> filmes = fiDAO.listarFilmes();

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme encontrado!");

        } else {
            for (Filme f : filmes) {
                System.out.println("ID: " + f.getId());
                System.out.println("TITULO: " + f.getTitulo());
                System.out.println("GENERO: " + f.getGenero());
                System.out.println("ANO LANÇAMENTO: " + f.getAnoLancamento());
                System.out.println("-----------------------------------------");
            }
        }

    }

    public static void ListarTodosAlugueis() {

        AluguelDAO aluDAO = new AluguelDAO();

        List<ListarTodosAlugueis> alugueis = aluDAO.ListarTodosAlugueis();

        if (alugueis.isEmpty()) {
            System.out.println("Nenhum aluguel encontrado!");

        } else {
            for (Aluguel a : alugueis) {
                System.out.println("ID: " + a.getId());
                System.out.println("TITULO: " + a.getClienteId());
                System.out.println("GENERO: " + a.getFilmeId());
                System.out.println("ANO LANÇAMENTO: " + a.getDevolucao());
                System.out.println("-----------------------------------------");
            }
        }


    }
}





