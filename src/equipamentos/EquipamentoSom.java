package equipamentos;
public class EquipamentoSom extends Equipamento {
    @Override
    public String toString() {
        return super.toString() + String.format(" / Som (%.1fW, %d canais)",
                this.potencia, this.canais);
    }

    private double potencia;
    private int canais;

    @Override
    public double calcularValorLocacao(int dias) {
        return getDiaria() * dias;
    }

    public EquipamentoSom(int codigo, String descricao, double diaria, double potencia, int canais) {
        super(codigo, descricao, diaria);
        this.potencia = potencia;
        this.canais = canais;
    }

    public void alteraPotencia(double pot){
        this.potencia = pot;
    }

    public void alteraCanais(int can){
        this.canais = can;
    }

}
