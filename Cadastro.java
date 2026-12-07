import java.util.ArrayList;

import Equipamentos.Equipamento;

public class Cadastro {
    private ArrayList<Equipamento> equipamentoList = new ArrayList<>();
    private ArrayList<Cliente> clientesList = new ArrayList<>();

    public void cadastraEquipamento(Equipamento e){
        equipamentoList.add(e);
    }

    public void cadastraCliente(Cliente c){
        clientesList.add(c);
    }

    public void printClientes(){
        for (Cliente c : clientesList){
            c.printCliente();
        }
    }

    public void printEquipamentos(int codigo){
        for (Equipamento e : equipamentoList){
            e.printEquipamento();
        }
    }
}
