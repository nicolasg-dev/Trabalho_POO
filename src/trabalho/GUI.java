package trabalho;

import java.util.Scanner;

import locacao.Locacao;

import java.util.ArrayList;

public class GUI{
    Cadastro cadastro;    
    ArrayList<Locacao> locacoesList;
    public GUI(Cadastro cadastro, ArrayList<Locacao> l){ // Construtor
        this.cadastro = cadastro;
        this.locacoesList = l;
    }

    Scanner scanner = new Scanner(System.in);
    public void executar() {
        int opcao;
        do {
            System.out.println("\nMenu\n");
            System.out.println("\nO que deseja fazer:");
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
                case 5 -> System.out.println("\nSaindo. ");
                case 6 -> System.out.println("\nSaindo. ");
                default -> System.out.println("\nOpção inválida. ");

            }
        } while (opcao != 5);
    }
}
