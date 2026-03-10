package br.com.conversor.view;

import br.com.conversor.service.ApiService;
import java.util.Scanner;

public class Menu {

    ApiService api = new ApiService();

    public void exibirMenu() {

        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {

            System.out.println("\nCONVERSOR DE MOEDAS");
            System.out.println("1 - Dólar -> Real");
            System.out.println("2 - Real -> Dólar");
            System.out.println("3 - Dólar -> Peso Argentino");
            System.out.println("4 - Peso Argentino -> Dólar");
            System.out.println("5 - Dólar -> Peso Chileno");
            System.out.println("6 - Peso Chileno -> Dólar");
            System.out.println("7 - Sair");

            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            if (opcao == 7) {
                System.out.println("Encerrando...");
                break;
            }

            System.out.print("Digite o valor: ");
            double valor = scanner.nextDouble();

            switch (opcao) {

                case 1:
                    api.converter("USD", "BRL", valor);
                    break;

                case 2:
                    api.converter("BRL", "USD", valor);
                    break;

                case 3:
                    api.converter("USD", "ARS", valor);
                    break;

                case 4:
                    api.converter("ARS", "USD", valor);
                    break;

                case 5:
                    api.converter("USD", "CLP", valor);
                    break;

                case 6:
                    api.converter("CLP", "USD", valor);
                    break;

                default:
                    System.out.println("Opção inválida");

            }

        } while (true);

    }

}
