package exercicio02;

public class Produto {
    public String nome;
    public double preco;
    public String categoria;

    public Produto(String nome, double preco, String categoria) {
        this.nome = nome;
        this.preco = preco;
        this.categoria = categoria;
    }

    public String getNome() {
        return nome;
    }
}
