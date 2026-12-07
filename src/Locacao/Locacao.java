package Locacao;
import java.util.ArrayList;
import Equipamentos.*;
import Trabalho.*;

public class Locacao {
    private ArrayList<Equipamento> equipamentoList;
    private ArrayList<Cliente> clientesList;
    public Locacao (Cadastro cadastro){ // Construtor recebe instancia de cadastro
        this.equipamentoList = cadastro.getEquipamentos();
        this.clientesList = cadastro.getClientes();
    }

    public void registraLocacao(Cliente c, Equipamento e){
        if (e.emUso()){
            
        }
    }
}
