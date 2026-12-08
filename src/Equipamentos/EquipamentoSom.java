package equipamentos;
public class EquipamentoSom extends Equipamento {
    private double potencia;
    private int canais;

    @Override
    public double calcularValorLocacao(int dias) {
        return getDiaria() * dias;
    }

    private EquipamentoSom(int dias) {
        super(dias);
    }
}
