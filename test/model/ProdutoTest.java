package model;
import model.Produto;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ProdutoTest {

    @Test
    void naoBaixarEstoqueQUandoValorMenorQueZero() {
        Produto produto = new Produto( "Fone Sem Fio gamer", 1 , 1, "fpne profissional para Jogos", 110.0);
        assertThrows(IllegalArgumentException.class, ()-> produto.baixarEstoque(-1));

        assertEquals(1, produto.getQuantidade());
    }

    @Test
    void  deveBaixarEstoqueQuandoValorValido(){
        Produto produto = new Produto( "Mouse Gamer", 2, 1 , "Mouse sem Fio Gamer", 120.0);
        int saldoRetornado = produto.baixarEstoque(1);

        assertEquals(0,saldoRetornado);
        assertEquals(0,produto.getQuantidade());
    }

   @Test
    void  naoBaixarEstoqueQuandoValorMaiorQueEstoque(){
        Produto produto = new Produto( "Teclado Gamer", 3, 1,  "Teclado sem Fio Gamer", 100.0 );
       assertThrows(IllegalArgumentException.class, ()-> produto.baixarEstoque(2));

        assertEquals(1,produto.getQuantidade());
    }

    @Test
    void naoAdicionarEstoqueQunadoValorMenorQueZEro(){
        Produto produto = new Produto( "Mousepad Speed", 4, 1, "Rapido", 99.0);
        assertThrows(IllegalArgumentException.class, ()-> produto.adicionarEstoque(-1));

        assertEquals(1,produto.getQuantidade());
    }

    @Test
    void  AdicinarEstoque(){
        Produto produto = new Produto( "Mousepad Speed", 5, 1, "Rapido", 99.0);
        int saldoRetornado = produto.adicionarEstoque(1);
        assertEquals(2,saldoRetornado);
        assertEquals(2,produto.getQuantidade());
    }
    @Test
    void retornaValorTotalNoEstoque(){
        Produto produto = new  Produto( "monitor", 6, 2, "Muito bom", 1399.91);
        double valorTotal = produto.calcularValorTotalEmEstoque();

        assertEquals(2799.82, valorTotal,0.001);
    }

    @Test
    void retornarDadosPosprodutoAdiconado(){
        Produto produto = new  Produto( "cadeira", 7, 1, "Muito bom", 1000.00);
        String texto = produto.toString();

        assertEquals("Codigo: 7 | Nome: cadeira | Quantidade: 1 | Descricao: Muito bom | Preco: 1000.00", texto);

    }



}






