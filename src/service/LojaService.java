package service;

import model.Produto;
import model.Venda;

import java.util.ArrayList;
import java.util.List;

public class LojaService {
    private List<Produto> produtos = new ArrayList<>();
    private List<Venda> vendas = new ArrayList<>();

    public void cadastrarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Produto nao pode ser nulo.");
        }
        if (existeProduto((produto.getCodigo()))) {
            throw new IllegalArgumentException("Codigo ja cadastrado!");
        }
        produtos.add(produto);
    }

    public boolean existeProduto(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                return true;
            }
        }
        return false;
    }

    public Produto buscarPorNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Nome nao pode ser nulo ou vazio.");
        }
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome.trim())){
                return p;
            }
        }
        throw new IllegalArgumentException("Produto nao Encontrado: " + nome);
    }

    public Produto buscarPorCodigo(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        throw new IllegalArgumentException("Produto nao Encontrado! Codigo: " + codigo);
    }


    public int reporEstoque(int codigo, int quantidade) {
        Produto produto = buscarPorCodigo(codigo);
        produto.adicionarEstoque(quantidade);

        return produto.getQuantidade();
    }

    public List<Produto> listarProdutos() { return produtos;
    }

    public Venda vender(int codigo, int quantidade) {
        Produto produto = buscarPorCodigo(codigo);
        produto.baixarEstoque(quantidade);
        Venda venda = new Venda(produto, quantidade);
        vendas.add(venda);
        return venda;
    }

    public List<Venda> listarVendas() {
        return vendas;
    }


    public double calcularFaturamento() {
        double total = 0;
        for (Venda v : vendas) {
            total += v.getValorTotalVenda();
        }
        return total;
    }


}

