package models;
public class Item {
    private String nome;
    private double valor;

    public String toString(){
        return this.getNome()+" - "+this.getValor();
    }

    public Item(String nome, double valor){
        this.nome = nome;
        this.valor = valor;
    }
    public double getValor() {
        return valor;
    }

    public String getNome(){
        return nome;
    }
}
