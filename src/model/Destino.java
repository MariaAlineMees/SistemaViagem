package model;

public class Destino {
    private String nome;
    private String cidade;
    private String pais;
    private double preco;

    public Destino(String nome, String cidade, String pais, double preco) {
        this.nome = nome;
        this.cidade = cidade;
        this.pais = pais;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public String getCidade() {
        return cidade;
    }

    public String getPais() {
        return pais;
    }

    public double getPreco() {
        return preco;
    }
}
