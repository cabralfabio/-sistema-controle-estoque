package app;
import java.util.Scanner;
import java.util.List;
import model.Produto;
import model.Venda;
import service.LojaService;
public class Main {
    public static void main(String[] args) {
        LojaService lojaService = new LojaService();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Repor estoque");
            System.out.println("4 - Vender");
            System.out.println("5 - Relatorio de vendas");
            System.out.println("6 - Sair");
            System.out.print("Digite a opcao desejada: ");

            int opcao = 0;
            try {
                opcao = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite apenas Numeros");
                continue;
            }

            switch (opcao) {
                case 1: {
                    try {
                        System.out.println("Digite o nome do produto: ");
                        String nome = sc.nextLine();
                        System.out.println("Digite o codigo do produto: ");
                        int codigo = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("Digite a quantidade do produto: ");
                        int quantidade = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("Digite a descricao do produto: ");
                        String descricao = sc.nextLine();
                        System.out.println("Digite o preco do produto: ");
                        double preco = Double.parseDouble(sc.nextLine().trim());

                        Produto produto = new Produto(nome, codigo, quantidade, descricao, preco);
                        lojaService.cadastrarProduto(produto);
                        System.out.println("Produto cadastrado com sucesso!");

                    } catch (NumberFormatException e) {
                        System.out.println("Apenas Numeros");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }

                case 2: {
                    List<Produto> listadeProdutos = lojaService.listarProdutos();
                    if (listadeProdutos.isEmpty()) {
                        System.out.println("Nenhum produto encontrado!");
                    } else {
                        for (Produto produto : listadeProdutos) {
                            System.out.println(produto);
                        }
                    }
                    break;
                }

                case 3: {
                    try {
                        System.out.println("Digite o codigo do produto: ");
                        int codigo = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("Digite o quantidade que ira ser adicionado ao estoque: ");
                        int quantidade = Integer.parseInt(sc.nextLine().trim());
                        int novoEstoque = lojaService.reporEstoque(codigo, quantidade);
                        System.out.println("Estoque adicionado com sucesso!");
                        System.out.println("Novo Estoque:" + novoEstoque);


                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida: digite apenas numeros (use ponto nos decimais).");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 4: {
                    try {
                        System.out.println("Digite o codigo do produto: ");
                        int codigo = Integer.parseInt(sc.nextLine().trim());
                        System.out.println("Digite a quantidade de venda do produto: ");
                        int quantidade = Integer.parseInt(sc.nextLine().trim());
                        Venda venda = lojaService.vender(codigo, quantidade);
                        System.out.println("Venda realizada com sucesso!");
                        System.out.println("Nome do Produto: " + venda.getProduto().getNome());
                        System.out.println("Quantidade: " + venda.getQuantidade());
                        System.out.println("Valor total: " + String.format("R$%.2f", venda.getValorTotalVenda()));
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida: digite apenas numeros (use ponto nos decimais).");
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                }
                case 5: {

                    if(lojaService.listarVendas().isEmpty()){
                        System.out.println("Nenhuma venda encontrada!");
                    }else {
                    double faturamento = lojaService.calcularFaturamento();

                    for (Venda v : lojaService.listarVendas()) {
                        System.out.println(v);
                    }
                    System.out.println("Faturamento Total Das Vendas: " + String.format("R$%.2f", faturamento));
                }
                    break;
                }


                case 6:
                    System.out.println("Ate logo!");
                    return;
                default:
                    System.out.println("Opcao invalida!");
            }


        }


    }
}
