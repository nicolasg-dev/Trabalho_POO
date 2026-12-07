package Locacao;
import java.util.ArrayList;
import Equipamentos.*;
import Trabalho.*;

public class Locacao {
    private int clienteid;
    private int codigo_equipamento;

    ValidaLocacao valida = new ValidaLocacao();
    private ArrayList<Locacao> locacoesList = new ArrayList<>();
    private ArrayList<Equipamento> equipamentoList;
    private ArrayList<Cliente> clientesList;
    public Locacao (Cadastro cadastro){ // Construtor recebe instancia de cadastro
        this.equipamentoList = cadastro.getEquipamentos();
        this.clientesList = cadastro.getClientes();
    }

    public void registraLocacao(Cliente c, Equipamento e){
            try {
                valida.validar(e);
            } catch (LocacaoException erro){
                System.out.println(erro.getMessage());
            }

            this.locacao
            e.alteraDisponivel();
    }
}
