import  java.util.Scanner;
import service.LojaService;

public static void main(String[] args) {
    LojaService lojaService = new LojaService();
    Scanner sc = new Scanner(System.in);

    while(true){
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Listar produtos");
        System.out.println("3 - Repor estoque");
        System.out.println("4 - Vender");
        System.out.println("5 - Relatorio de vendas");
        System.out.println("6 - Sair");
        System.out.print("Digite a opcao desejada: ");

        int opcao = 0;
        try {
            opcao = Integer.parseInt(sc.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Digite apenas Numeros");
        }

        switch (opcao) {
            case 6:
                System.out.println("ate Logo! ");
                return;
                default:
                    System.out.println("opcao invalida!");
        }



    }




}
