package locacao;
import java.util.ArrayList;
import equipamentos.*;
import trabalho.*;

public class Locacao {
    private int id_cliente;
    private int codigo_equipamento;
    private int diasContratados;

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

    public void registraLocacao(Cliente c, Equipamento e, int dias) throws LocacaoException {
        if (dias <= 0) {
            throw new LocacaoException("Quantidade de dias deve ser maior que zero!");
        }
        valida1.validar(e); // Chama a classe validar para validar se o equipamento está disponível
        valida2.validar(c, e.getCodigo()); // Verifica se o cliente já alocou o equipamento

        this.diasContratados = dias;
        this.id_cliente = c.getId();
        this.codigo_equipamento = e.getCodigo();
        e.alteraDisponivel();
        c.fazerLocacao(this);
    }

    public void devolucao(Cliente c, Equipamento e, int diasUtilizados) {
        if (e.emUso() && this.codigo_equipamento == e.getCodigo()) {
            if (diasUtilizados <= this.diasContratados) {
                System.out.println("Devolução dentro do prazo!");
            } else {
                int diasAtraso = diasUtilizados - this.diasContratados;
                double valorBase = e.calcularValorLocacao(this.diasContratados);
                double multa = valorBase * 0.10 * diasAtraso; //  10% do valor por dia de atraso
                System.out.printf("Devolução em atraso (%d dia(s))! Multa de R$ %.2f%n", diasAtraso, multa);
            }
            e.alteraDisponivel();
        }
    }
}
