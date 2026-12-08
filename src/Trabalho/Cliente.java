package trabalho;

import java.util.ArrayList;

import locacao.Locacao;


public class Cliente {
    private ArrayList<Locacao> locacoesList = new ArrayList<>();
    private int id;
    private String nome;
    private String telefone;
    private String email;

    public void alteraId(int id) {
        this.id = id;
    }

    public String getNome(){
        return this.nome = nome;
    }

    public void alteraNome(String descricao) {
        this.nome = descricao;
    }

    public void alteraTelefone(String numero) {
        this.telefone = numero;
    }

    public void alteraEmail(String email) {
        this.email = email;
    }

    public void fazerLocacao(Locacao l){
        this.locacoesList.add(l);
    }

    public boolean jaAlocado(int codigo){
        for (Locacao l : locacoesList){
            if (l.getCodigo() == codigo) return true;
        } 
        return false;
    }   

    public int getId(){
        return this.id;
    }

    public void listarAlocacoes(){
        if(locacoesList.isEmpty()){
            System.out.println("Nenhuma locação foi registrada para o cliente: " + getNome());
            return;
        }
        for (Locacao l : locacoesList){
            System.out.printf("Nome: %s; Telefone: %s; Email: %s\n",this.nome, this.telefone, this.email);
        } 
    }
    public void printCliente(){
        System.out.printf("Id: %d; Nome: %s; Telefone: %s; Email: %s\n", this.id, getNome(), this.telefone, this.email);
    }
}
