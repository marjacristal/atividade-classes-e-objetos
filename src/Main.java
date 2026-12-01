import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Carro carros[] = new Carro[50];
        int totalCarros = 0;
        int escolhaUsuario;

        do {
            System.out.println("---------------------------------------------------");
            System.out.println("        Sistema de Cadastramento de Carros");
            System.out.println("---------------------------------------------------");
            System.out.println("1 - Cadastrar carros");
            System.out.println("2 - Exibir carros cadastrados");
            System.out.println("3 - Sair");
            System.out.print("\nDigite uma opção para continuar: ");

            escolhaUsuario = sc.nextInt();
            sc.nextLine();

            switch (escolhaUsuario) {

                case 1:
                    if (totalCarros == 50) {
                        System.out.println("-----------Limite de cadastro atingido!------------");
                    } else {
                        System.out.print("Quantos carros serão cadastrados? ");
                        int qtCarros = sc.nextInt();
                        sc.nextLine();

                        if (qtCarros > 0 && qtCarros <= (50 - totalCarros)) {
                            totalCarros = adicionarCarros(carros, totalCarros, qtCarros, sc);
                            exibirCarros(carros, totalCarros, totalCarros);
                        } else {
                            System.out.println("Quantidade inválida! Você pode cadastrar mais " + (50 - totalCarros) + " carros.");
                        }
                    }
                    break;

                case 2:
                    if (totalCarros == 0) {
                        System.out.println("-------------Nenhum carro cadastrado!--------------");
                    } else {
                        exibirCarros(carros, totalCarros, totalCarros);
                    }
                    break;

                case 3:
                    System.out.println("Encerrando programa\nAté a próxima! ;*");
                    break;

                default:
                    System.out.println("--------Opção inválida! Escolha novamente.---------");
                    break;
            }
        } while (escolhaUsuario != 3);

        sc.close();
    }

    public static int adicionarCarros(Carro[] carros, int totalCarros, int qtCarros, Scanner sc) {

        System.out.println("---------------------------------------------------");
        System.out.println("           Iniciando cadastramento");
        System.out.println("---------------------------------------------------");

        for (int i = totalCarros; i < qtCarros + totalCarros; i++) {
            System.out.println("Cadastro Carro " + (i + 1));

            System.out.print("Nome do modelo: ");
            String nomeCarro = sc.nextLine();

            System.out.print("Preço do modelo: ");
            double precoCarro = sc.nextDouble();
            sc.nextLine();

            System.out.print("Cor do modelo: ");
            String corCarro = sc.nextLine();
            System.out.println();


            carros[i] = new Carro(nomeCarro, precoCarro, corCarro);
        }

        return totalCarros + qtCarros;
    }

    public static void exibirCarros(Carro[] carros, int qtCarros, int totalCarros) {

        System.out.println("---------------------------------------------------");
        System.out.println("                 Carros cadastrados");
        System.out.println("---------------------------------------------------");
        System.out.println("\nTotal:" + totalCarros);
        System.out.println();

        for (int i = 0; i < qtCarros; i++) {
            System.out.println("Nome do modelo: " + carros[i].nome);
            System.out.println("Preço do modelo: " + carros[i].preco);
            System.out.println("Cor do modelo: " + carros[i].cor);
            System.out.println();
        }

    }
}
