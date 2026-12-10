import java.util.ArrayList;

import equipamentos.*;
import locacao.*;
import trabalho.*;
import interfaceGrafica.TelaInterface;

public class Main {
         static void main (String[] args){
        ArrayList<Locacao> l = new ArrayList<>();
        Cadastro cadastro = new Cadastro();
        Cliente c1 = new Cliente();
        Cliente c2 = new Cliente();  
        Equipamento e1 = new Equipamento(11, "Furadeira", 200);
        Equipamento e2 = new Equipamento(12, "Lava-louça", 300);

        Locacao l1 = new Locacao();
        Locacao l2 = new Locacao();

        c1.alteraNome("Nicolas");
        c1.alteraId(123);
        c1.alteraTelefone("57 7654-3241");
        c1.alteraEmail("lacta@sonhos.com");

        c2.alteraNome("Renato");
        c2.alteraId(124);
        c2.alteraTelefone("23 5243-1443");
        c2.alteraEmail("nsei@sonhos.com");
        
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