import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Produto p = new Produto(1, "arroz", 100);
        System.out.println(p.getDados());
        p.aumentarValor(50);
        System.out.println(p.getDados());

        //p1 e p2 guarda informação em endereço diferente, já que é dois objetos diferentes
        //Ex: p1.equals(p2) --> pega informação que está dentro do objeto
        //if(p1 == p2) --> falso
        //Produto p1 = new Produto(2, "batata", 80);
        //System.out.println(p1.getDados());
        //Produto p2 = new Produto(2, "batata", 80);
        //System.out.println(p2.getDados());
    }
}
