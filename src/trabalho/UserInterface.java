package trabalho;

import java.util.Scanner;
import locacao.Locacao;
import java.util.ArrayList;

public class UserInterface{
    Cadastro cadastro;    
    ArrayList<Locacao> locacoesList;
    public UserInterface(Cadastro cadastro, ArrayList<Locacao> l){ // Construtor
        this.cadastro = cadastro;
        this.locacoesList = l;
    }

    Scanner scanner = new Scanner(System.in);
    public void executar() {
        int opcao;
        do {
            System.out.println("\nMenu\n");
            System.out.println("O que deseja fazer:");
            System.out.println("1. Listar equipamentos cadastrados");
            System.out.println("2. Listar equipamentos disponíveis");
            System.out.println("3. Listar clientes");
            System.out.println("4. Listar todas as locacoes ativas");
            System.out.println("5. Listar historico de locacoes de cliente");
            System.out.println("6. Sair");
            System.out.print("Opção: ");
            opcao = //Integer.parseInt(scanner.nextLine());
                    scanner.nextInt();

            switch (opcao) {
                case 1 -> cadastro.printEquipamentos();
                case 2 -> cadastro.printEquipamentosDisponiveis();
                case 3 -> cadastro.printClientes();
                case 4 -> {
                    for (Locacao l : locacoesList){
                        l.printLocacao();
                    }
                }
                case 5 -> {
                    
                    System.out.print("Digite o nome do cliente: ");
                    String nome_cliente = scanner.next();

                    ArrayList<Cliente> cList = cadastro.getClientes();
                    for (Cliente c : cList){
                        if (nome_cliente.equals(c.getNome())) c.listarAlocacoes();
                    }             
                }
                case 6 -> {
                    System.out.println("\nSaindo. ");
                    scanner.close();
                }
                default -> System.out.println("\nOpção inválida. ");

            }
        } while (opcao != 6);
    }
}
