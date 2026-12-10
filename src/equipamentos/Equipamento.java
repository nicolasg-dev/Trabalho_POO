package equipamentos;
public class Equipamento {
    @Override
    public String toString() {
        String status = emUso() ? "Em uso" : "Disponível";
        return String.format("Código: %d / %s / Diária: R$ %.2f / %s",
                getCodigo(), getDescricao(), getDiaria(), status);
    }

    private boolean disponivel;
    private int codigo;
    private String descricao;
    private double diaria;
    private int dias;

    public boolean emUso(){
        return !this.disponivel;
    }
    
    public Equipamento(int codigo, String descricao, double diaria) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.diaria = diaria;
        this.disponivel = true;
    }

    public void alteraDias(int dias){
        this.dias = dias;
    }

    public void alteraDisponivel(){
        this.disponivel = !this.disponivel;
    }

    public void alteraCodigo(int codigo){
        this.codigo = codigo;
    }

    public void alteraDescricao(String descricao){
        this.descricao = descricao;
    }

    public void alteraDiaria(double diaria){
        this.diaria = diaria;
    }

    public int getCodigo(){
        return this.codigo;
    }

    public double getDiaria() {
        return diaria;
    }

    public String getDescricao(){
        return descricao;
    }

    public void printEquipamento(){
        System.out.printf("Codigo: %d; Descrição: %s; Valor Diaria %f; Dias: %d\n", this.codigo, this.descricao, this.diaria, this.dias);
    }

    public double calcularValorLocacao(int dias){
        return getDiaria() * dias;
    }
}
