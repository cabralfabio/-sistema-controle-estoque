package model;

public class Venda {
    private Produto produto;
    private int idVenda;
    private int quantidade;
    private double valorTotalVenda;
    private static int proximoId = 1;


    public Venda(Produto produto, int quantidade) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto invalido, entrada Nula.");
        }
        this.produto = produto;

        if (quantidade < 1) {
            throw new IllegalArgumentException("Quantidade precisa ser maior que zero.");
        }
        this.quantidade = quantidade;

        this.idVenda = proximoId;
        proximoId++;
        this.valorTotalVenda = produto.getPreco() * this.quantidade;

    }

    public int getIdVenda() {
        return idVenda;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getValorTotalVenda() {
        return valorTotalVenda;
    }

    public Produto getProduto() {
        return produto;
    }


    @Override
    public String toString() {
        return String.format("ID venda: %d | Produto: %s | Qtd: %d | Total: %.2f ",
                idVenda, produto.getNome(), quantidade, valorTotalVenda);
    }
}

