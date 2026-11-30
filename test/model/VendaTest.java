package model;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VendaTest{

        @Test
        void naoDeveCriarVendaComProdutoNulo() {
                IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () ->
                        new Venda(null, 1)
                );

                assertEquals("Produto invalido, entrada Nula.", e.getMessage());
        }
        @Test
        void naoPodeSerMenorQueUm(){
                Produto produto = new Produto("Monitor", 1, 10, "Monitor gamer", 1000.0);
                IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () ->
                        new Venda(produto, -1)
                );
                assertEquals("Quantidade precisa ser maior que zero.", e.getMessage());
        }
        @Test
        void deveCalcularValorTotalVenda(){
                Produto produto = new Produto("Monitor", 2, 10, "Monitor gamer", 1000.0);
                Venda venda = new Venda(produto, 9 );

                assertEquals(9000.0, venda.getValorTotalVenda(),0.001);

        }

        @Test
        void naoDeveAlterarEstoqueAoCriarVenda(){
                Produto produto = new Produto("Monitor", 3, 10, "Monitor gamer", 1000.0);
                new Venda(produto, 9 );

                assertEquals(10, produto.getQuantidade());
        }

        @Test
        void idSequenciaAumentaEmCadaVenda(){
                Produto produto = new Produto("Monitor", 4, 10, "Monitor gamer", 1000.0);
                Venda primeira = new Venda(produto, 1 );
                Venda segunda = new Venda(produto, 2 );

                assertEquals(primeira.getIdVenda() + 1 , segunda.getIdVenda());

        }

        }



