package principal;
import models.Cartao;
import models.Item;

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int loop = 1;
        System.out.println("Digite o limite do cartão:");
        var cartao = new Cartao(scan.nextInt());
        while(loop == 1){
            try {
                System.out.println("Digite a descrição do produto:");
                String desc = scan.next();
                System.out.println("Digite o valor do produto:");
                double value = scan.nextDouble();
                if(!cartao.possoComprar(value)){
                    System.out.println("Saldo insuficiente!");
                    break;
                }
                cartao.adicionarCarrinho((new Item(desc, value)));
                cartao.Comprar(value);
            } catch (Exception e) {
                System.out.println("Erro na compra!");
                break;
            }
            System.out.println("Compra Realizada!");
            System.out.println("Digite 0 para sair ou 1 para continuar:");
            loop = scan.nextInt();
        }
        System.out.println("********************\n");
        cartao.listar();
        System.out.println("********************\n\nSaldo do cartão: "+cartao.getSaldo());
    }
}
