package equipamentos;
public class EquipamentoProjecao extends Equipamento {
    private String resolucao;
    private double luminosidade;

    @Override
    public double calcularValorLocacao(int dias) {
        double valorBase = getDiaria() * dias;
        if (dias >= 5) {
            return valorBase * 0.90;
        }
        return valorBase;
    }

    public EquipamentoProjecao(int dias) {
        super(dias);
    }
    
    public void alteraResolucao(String res){
        this.resolucao = res;
    }

    public void alteraLuminosidade(double lum){
        this.luminosidade = lum;
    }
    
}
