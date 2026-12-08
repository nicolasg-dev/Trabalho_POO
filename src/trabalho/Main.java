package trabalho;
import java.util.ArrayList;

import equipamentos.*;
import locacao.Locacao;

public class Main {
    public static void main (String[] args){
        ArrayList<Locacao> l = new ArrayList<>();
        Cadastro cadastro = new Cadastro();
        Cliente c1 = new Cliente();
        Cliente c2 = new Cliente();  
        Equipamento e1 = new Equipamento(0);
        Equipamento e2 = new Equipamento(0);

        c1.alteraNome("Nicolas");
        c1.alteraId(123);
        c1.alteraTelefone("57 7654-3241");
        c1.alteraEmail("lacta@sonhos.com");

        c2.alteraNome("Pablo");
        c2.alteraId(124);
        c2.alteraTelefone("23 5243-1443");
        c2.alteraEmail("nsei@sonhos.com");

        e1.alteraDescricao("Furadeira");
        e1.alteraCodigo(0);
        e1.alteraDiaria(2000);

        e2.alteraDescricao("Geladeira");
        e2.alteraCodigo(2);
        e2.alteraDiaria(4000);  
        
        cadastro.cadastraCliente(c1);
        cadastro.cadastraCliente(c2);        

        cadastro.cadastraEquipamento(e1);
        cadastro.cadastraEquipamento(e2);

        new GUI(cadastro, l);
    }
}