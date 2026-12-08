package equipamentos;
public class EquipamentoIluminacao extends Equipamento {
    private double potencia;
    private String tipo;

    @Override
    public double calcularValorLocacao(int dias) {
        return (getDiaria() * dias) * 1.10;
    }

    public EquipamentoIluminacao(int dias) {
        super(dias);
    }
}
