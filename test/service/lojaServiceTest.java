package service;

import model.Produto;
import model.Venda;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class lojaServiceTest {

    @Test
    void deveCadastrarProduto() {
        LojaService lojaService = new LojaService();
        Produto produto = new Produto("Monitor", 1, 10, "Monitor gamer", 1000.0);
        lojaService.cadastrarProduto(produto);
        assertEquals(1, lojaService.listarProdutos().size());
    }

    @Test
    void deveFormatarProdutoCorretamenteAoListar() {
        LojaService lojaService = new LojaService();
        Produto produto1 = new Produto("Monitor", 1, 10, "Monitor gamer 24 polegadas", 1000.0);
        Produto produto2 = new Produto("Teclado", 2, 15, "Teclado mecanico switch vermelho", 250.0);
        Produto produto3 = new Produto("Mouse", 3, 20, "Mouse sem fio alta precisao", 180.0);
        Produto produto4 = new Produto("Headset", 4, 8, "Headset gamer com microfone", 320.0);
        Produto produto5 = new Produto("Webcam", 5, 12, "Webcam full HD para chamadas", 210.0);
        Produto produto6 = new Produto("SSD", 6, 25, "SSD NVMe de 1TB", 450.0);

        lojaService.cadastrarProduto(produto1);
        lojaService.cadastrarProduto(produto2);
        lojaService.cadastrarProduto(produto3);
        lojaService.cadastrarProduto(produto4);
        lojaService.cadastrarProduto(produto5);
        lojaService.cadastrarProduto(produto6);

        assertEquals("Codigo: 1 | Nome: Monitor | Quantidade: 10 | Descricao: Monitor gamer 24 polegadas | Preco: 1000.00", lojaService.listarProdutos().get(0).toString());
    }

    @Test
    void naoDeveCadastrarProdutoNull() {
        LojaService lojaService = new LojaService();

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> lojaService.cadastrarProduto(null));
        assertEquals("Produto nao pode ser nulo.", ex.getMessage());
    }

    @Test
    void naoDeveCadastrarProdutocodigoIgual() {
        LojaService lojaService = new LojaService();
        Produto produto1 = new Produto("Monitor", 1, 10, "Monitor gamer", 1000.0);
        Produto produto2 = new Produto("Monitor", 1, 10, "Monitor gamer", 1000.0);
        lojaService.cadastrarProduto(produto1);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> lojaService.cadastrarProduto(produto2));
        assertEquals("Codigo ja cadastrado!", ex.getMessage());
        assertEquals(1, lojaService.listarProdutos().size());
    }

    @Test
    void deveRetornarSeProdutoExistePorNome() {
        LojaService lojaService = new LojaService();
        Produto produto1 = new Produto("Monitor", 1, 10, "Monitor gamer", 1000.0);
        lojaService.cadastrarProduto(produto1);

        Produto encontrado = lojaService.buscarPorNome("Monitor");
        assertNotNull(encontrado);
        assertEquals("Monitor", encontrado.getNome());
    }

    @Test
    void deveRetornarErroAonaoAcharProduto() {
        LojaService lojaService = new LojaService();
        Produto produto1 = new Produto("Monitor", 1, 10, "Monitor gamer", 1000.0);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> lojaService.buscarPorNome("mouse"));
        lojaService.cadastrarProduto(produto1);
        ;
        assertEquals("Produto nao Encontrado: mouse", ex.getMessage());
    }

    @Test
    void deveRetornarErroAoNaoencontrarProdutoPorNome() {
        LojaService lojaService = new LojaService();
        Produto produto1 = new Produto("Monitor", 1, 10, "Monitor gamer", 1000.0);
        lojaService.cadastrarProduto(produto1);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> lojaService.buscarPorCodigo(2));
        assertEquals("Produto nao Encontrado! Codigo: " + 2, ex.getMessage());
    }

    @Test
    void deveSomarQuantidadeAoEstoqueAoReporProduto() {
        LojaService lojaService = new LojaService();
        Produto produto1 = new Produto("Monitor", 1, 5, "Monitor gamer", 1000.0);
        lojaService.cadastrarProduto(produto1);
        lojaService.reporEstoque(1, 10);

        assertEquals(15, produto1.getQuantidade());
    }

    @Test
    void naoDeverReporProdutoInexistente() {
        LojaService lojaService = new LojaService();
        Produto produto1 = new Produto("Monitor", 1, 5, "Monitor gamer", 1000.0);
        lojaService.cadastrarProduto(produto1);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> lojaService.reporEstoque(2, 1));
        assertEquals("Produto nao Encontrado! Codigo: " + 2, ex.getMessage());
    }

    @Test
    void reporQuantidadeInvalida() {
        LojaService lojaService = new LojaService();
        Produto produto1 = new Produto("Monitor", 1, 5, "Monitor gamer", 1000.0);
        lojaService.cadastrarProduto(produto1);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> lojaService.reporEstoque(1, -1));
        assertEquals("Reposicao invalida.", ex.getMessage());
        assertEquals(5, produto1.getQuantidade());
    }

    @Test
    void venderMaissQueEstoqueDeveRetornarExecessao() {
        LojaService lojaService = new LojaService();
        Produto produto1 = new Produto("Monitor", 1, 5, "Monitor gamer", 1000.0);
        lojaService.cadastrarProduto(produto1);

        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> lojaService.vender(1, 6));
        assertEquals("baixa invalida, valor maior que estoque!", ex.getMessage());
        assertEquals(5, produto1.getQuantidade());
        assertEquals(0, lojaService.listarVendas().size());

    }



    @Test
    void naoDeveVenderComCodigoInexistente() {
        LojaService lojaService = new LojaService();
        Produto produto1 = new Produto("Monitor", 1, 5, "Monitor gamer", 1000.0);
        Produto produto2 = new Produto("buraco", 2, 2, "buraco gamer", 1000.0);
        lojaService.cadastrarProduto(produto1);
        lojaService.cadastrarProduto(produto2);
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> lojaService.vender(3, 1));
        assertEquals("Produto nao Encontrado! Codigo: " + 3, ex.getMessage());
        assertEquals(0, lojaService.listarVendas().size());
    }


    @Test
    void deveRealizarVendaEAtualizarEstoqueEFaturamento() {
        LojaService lojaService = new LojaService();
        Produto produto = new Produto("Monitor", 2, 10, "Monitor gamer", 1000.0);
        lojaService.cadastrarProduto(produto);

        Venda venda = lojaService.vender(2, 3);

        assertEquals(3, venda.getQuantidade());
        assertEquals(3000.0, venda.getValorTotalVenda());
        assertEquals(7, produto.getQuantidade());
        assertEquals(1, lojaService.listarVendas().size());
        assertEquals(3000.0, lojaService.calcularFaturamento());


    }
}
