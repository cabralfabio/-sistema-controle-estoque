package model;

public class Produto {
    private String nome;
    private int codigo;
    private int quantidade;
    private String descricao;
    private double preco;

    public Produto( String nome, int codigo, int quantidade, String descricao, double preco) {


        if (codigo < 1 ){
            throw new IllegalArgumentException("Codigo invalido.  ");
        }
            this.codigo = codigo;


        if (nome == null || nome.isBlank()) {
           throw new IllegalArgumentException("Nome invalido.");
        }
            this.nome = nome.trim();

        if  (quantidade < 1) {
            throw new IllegalArgumentException("quantidade invalida.");
        }
            this.quantidade = quantidade;

        if (descricao == null || descricao.isBlank()) {
            throw new IllegalArgumentException("Descricao invalida.");
        }
            this.descricao = descricao.trim();

        if  (preco <=0) {
            throw new IllegalArgumentException("preco invalido.");
        }
            this.preco = preco;

    }


    public String getNome() {
        return nome;
    }
    public int getCodigo() {
        return codigo;
     }
    public int getQuantidade() {
       return quantidade;
    }
    public String getDescricao() {
        return descricao;
    }
    public double getPreco() {
        return preco;
    }

   public int adicionarEstoque(int valor) {
       if (valor <= 0) {
           throw new IllegalArgumentException("Reposicao invalida.");
       } else{
           this.quantidade += valor;
       } return this.quantidade;
   }

    public int baixarEstoque(int valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Baixa no estoque invalida, valor menor que zero!.");
        }

        if (valor > this.quantidade) {
            throw new IllegalArgumentException("baixa invalida, valor maior que estoque!");
        }

        if (valor > 0 && valor <= this.quantidade)
        {
             this.quantidade -= valor;
        }
        return this.quantidade;
    }


    public double calcularValorTotalEmEstoque() {
        return this.preco * this.quantidade;

    }


    public String toString() {
        return String.format( "Codigo: %d | Nome: %s | Quantidade: %d | Descricao: %s | Preco: %.2f", codigo, nome, quantidade, descricao, preco );

    }
}


