package equipamentos;
public class EquipamentoSom extends Equipamento {
    private double potencia;
    private int canais;

    @Override
    public double calcularValorLocacao(int dias) {
        return getDiaria() * dias;
    }

    public EquipamentoSom(int dias) {
        super(dias);
    }

    public void alteraPotencia(double pot){
        this.potencia = pot;
    }

    public void alteraCanais(int can){
        this.canais = can;
    }

}
