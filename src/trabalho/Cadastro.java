package trabalho;
import java.util.ArrayList;

import equipamentos.*;

public class Cadastro {
    private ArrayList<Equipamento> equipamentoList = new ArrayList<>();
    private ArrayList<Cliente> clientesList = new ArrayList<>();

    public void cadastraEquipamento(Equipamento e){
        equipamentoList.add(e);
    }

    public void cadastraCliente(Cliente c){
        clientesList.add(c);
    }

    public ArrayList<Equipamento> getEquipamentos(){
        return equipamentoList;
    }

    public ArrayList<Cliente> getClientes(){
        return clientesList;
    }

    public void printClientes(){
        for (Cliente c : clientesList){
            c.printCliente();
        }
    }

    public void printEquipamentos(){
        for (Equipamento e : equipamentoList){
            e.printEquipamento();
        }
    }

    public void printEquipamentosDisponiveis(){
        for (Equipamento e : equipamentoList){
            if (!e.emUso()) e.printEquipamento();
        }
    }    
}
