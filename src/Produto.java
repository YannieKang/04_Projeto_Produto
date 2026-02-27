public class Produto {
    //variavel global
    int codigo;
    String nome;
    double valor;

    //construtor
    //variavel local
    public Produto(int codigo, String nome, double valor){
        //this pega a variavel global do objeto
        this.codigo = codigo;
        this.nome = nome;
        this.valor = valor;
    }

    public void aumentarValor(double porcentagem){
        valor *= (1 + porcentagem / 100)  ;
    }

    public String getDados(){
        return codigo + "\n" + nome + "\n" + valor;
    }


}
