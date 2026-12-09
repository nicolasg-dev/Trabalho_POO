import java.util.ArrayList;

import equipamentos.*;
import locacao.*;
import trabalho.*;
import interfaceGrafica.TelaInterface;

public class Main {
    public static void main (String[] args){
        ArrayList<Locacao> l = new ArrayList<>();
        Cadastro cadastro = new Cadastro();
        Cliente c1 = new Cliente();
        Cliente c2 = new Cliente();  
        Equipamento e1 = new Equipamento(0);
        Equipamento e2 = new Equipamento(0);

        Locacao l1 = new Locacao();
        Locacao l2 = new Locacao();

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
        
        try{
            l1.registraLocacao(c1, e1, 5);
            l.add(l1);
        } catch(LocacaoException exception){}

        try{
            l2.registraLocacao(c2, e2, 3);
            l.add(l2);            
        } catch(LocacaoException exception){}


        cadastro.cadastraCliente(c1);
        cadastro.cadastraCliente(c2);        

        cadastro.cadastraEquipamento(e1);
        cadastro.cadastraEquipamento(e2);
        
        new TelaInterface(cadastro).setVisible(true);
;
    }
}