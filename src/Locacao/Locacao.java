package locacao;
import java.util.ArrayList;
import equipamentos.*;
import trabalho.*;

public class Locacao {
    private int id_cliente;
    private int codigo_equipamento;

    public int getId(){
        return this.id_cliente;
    }

    public int getCodigo(){
        return this.codigo_equipamento;
    }

    
    ValidaEquipamentoDisponivel valida1 = new ValidaEquipamentoDisponivel();
    ValidaLocacaoFeita valida2 = new ValidaLocacaoFeita();
    private ArrayList<Equipamento> equipamentoList;
    private ArrayList<Cliente> clientesList;
    public Locacao (Cadastro cadastro){ // Construtor recebe instancia de cadastro
        this.equipamentoList = cadastro.getEquipamentos();
        this.clientesList = cadastro.getClientes();
    }

    public void registraLocacao(Cliente c, Equipamento e){
            try {
                valida1.validar(e); // Chama a classe validar para validar se o equipamento está disponível
                valida2.validar(c, e.getCodigo()); // Verifica se o cliente já alocou o equipamento
            } catch (LocacaoException erro){
                System.out.println(erro.getMessage());
            }

            this.id_cliente = c.getId();
            this.codigo_equipamento = e.getCodigo();
            e.alteraDisponivel();
    }
}
