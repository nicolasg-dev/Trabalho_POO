package equipamentos;
public class EquipamentoIluminacao extends Equipamento {
    @Override
    public String toString() {
        return super.toString() + String.format(" / Iluminação (%s, %.1fW)",
                this.tipo, this.potencia);
    }

    private double potencia;
    private String tipo;

    @Override
    public double calcularValorLocacao(int dias) {
        return (getDiaria() * dias) * 1.10;
    }

    public EquipamentoIluminacao(int codigo, String descricao, double diaria, String tipo, double potencia) {
        super(codigo, descricao, diaria);
        this.tipo = tipo;
        this.potencia = potencia;
    }
    
    public void alteraPotencia(double pot){
        this.potencia = pot;
    }

    public void alteraTipo(String tipo){
        this.tipo = tipo;
    }
}
