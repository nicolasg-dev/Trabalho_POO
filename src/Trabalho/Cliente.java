package Trabalho;
public class Cliente {
    private int id;
    private String nome;
    private String telefone;
    private String email;

    public void alteraId(int id) {
        this.id = id;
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

    public void printCliente(){
        System.out.printf("Id: %d; Nome: %s; Telefone: %s; Email: %s\n", this.id, this.nome, this.telefone, this.email);
    }
}
