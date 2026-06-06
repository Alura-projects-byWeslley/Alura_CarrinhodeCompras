package models;

import java.util.ArrayList;
import java.util.List;

public class Cartao {
    private double credito;
    private double saldo;
    private List<Item> carrinho;

    public void listar(){
        for (Item produto : carrinho){
            System.out.println(produto);
        }
    }

    public Cartao(int credito){
        this.credito = credito;
        this.saldo = credito;
        this.carrinho = new ArrayList<>();
    }

    public boolean possoComprar(double value){
        if (this.saldo < value){
            return false;
        }   return true;
    }

    public void adicionarCarrinho(Item i){
        this.carrinho.add(i);
    }

    public double getSaldo(){
        return saldo;
    }

    public void Comprar(double valor){
        saldo-= valor;
    }
}
