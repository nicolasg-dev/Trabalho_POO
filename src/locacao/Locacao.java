package locacao;
import java.util.ArrayList;
import equipamentos.*;
import trabalho.*;

public class Locacao {
    private Cliente cliente;
    private Equipamento equipamento;
    private int diasContratados;
    private boolean terminada;

    public int getId(){
        return this.cliente.getId();
    }

    public int getCodigo(){
        return this.equipamento.getCodigo();
    } 

    ValidaEquipamentoDisponivel valida1 = new ValidaEquipamentoDisponivel();
    ValidaLocacaoFeita valida2 = new ValidaLocacaoFeita();
    private ArrayList<Equipamento> equipamentoList;
    private ArrayList<Cliente> clientesList;
    public Locacao (Cadastro cadastro){ // Construtor recebe instancia de cadastro
        this.equipamentoList = cadastro.getEquipamentos();
        this.clientesList = cadastro.getClientes();
    }

    public void registraLocacao(Cliente c, Equipamento e, int dias) throws LocacaoException {
        if (dias <= 0) {
            throw new LocacaoException("Quantidade de dias deve ser maior que zero!");
        }
        valida1.validar(e); // Chama a classe validar para validar se o equipamento está disponível
        valida2.validar(c, e.getCodigo()); // Verifica se o cliente já alocou o equipamento

        this.diasContratados = dias;
        this.equipamento.alteraDias(dias);
        this.cliente = c;
        this.equipamento = e;
        e.alteraDisponivel();
        c.fazerLocacao(this);
        this.terminada = false;
    }

    public void devolucao(Cliente c, Equipamento e, int diasUtilizados) {
        if (e.emUso() && this.equipamento.getCodigo() == e.getCodigo()) {
            if (diasUtilizados <= this.diasContratados) {
                System.out.println("Devolução dentro do prazo!");
            } else {
                int diasAtraso = diasUtilizados - this.diasContratados;
                double valorBase = e.calcularValorLocacao(this.diasContratados);
                double multa = valorBase * 0.10 * diasAtraso; //  10% do valor por dia de atraso
                System.out.printf("Devolução em atraso (%d dia(s))! Multa de R$ %.2f%n", diasAtraso, multa);
            }

            e.alteraDisponivel();
            this.terminada = true;
        }
    }

    public void printLocacao(){
        if (equipamento.emUso()){
            System.out.printf("Locacao do cliente: %s;\nEquipamento: %s, locado por %d dias\n", this.cliente.getNome(), this.equipamento.getDescricao(), this.diasContratados);
        }
    }
}
