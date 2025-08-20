package view;

import java.util.Scanner;

public class AgenciaView {
    private Scanner scanner = new Scanner(System.in);

    public int mostrarMenuClientes() {
        System.out.println("Escolha o cliente:");
        System.out.println("1 - Aline");
        System.out.println("2 - Bruno");
        System.out.println("3 - Carla");
        System.out.println("4 - Daniel");
        System.out.println("5 - Fernanda");
        System.out.println("6 - Gustavo");
        System.out.print("Digite a opção: ");
        return scanner.nextInt();
    }

    public int mostrarMenuDestinos() {
        System.out.println("Escolha o destino:");
        System.out.println("1 - Rio de Janeiro");
        System.out.println("2 - São Paulo");
        System.out.println("3 - Salvador");
        System.out.println("4 - Paris");
        System.out.println("5 - Nova York");
        System.out.println("6 - Tóquio");
        System.out.print("Digite a opção: ");
        return scanner.nextInt();
    }

    public int mostrarMenuPagamento() {
        System.out.println("Escolha a forma de pagamento:");
        System.out.println("1 - Cartão");
        System.out.println("2 - Pix");
        System.out.print("Digite a opção: ");
        return scanner.nextInt();
    }

    public void mostrarMensagem(String mensagem) {
        System.out.println(mensagem);
    }

    public void mostrarConfirmacao(String nomeCliente, String cidadeDestino, String formaPagamento) {
        System.out.println("Reserva confirmada para " + nomeCliente + "!");
        System.out.println("Destino: " + cidadeDestino);
        System.out.println("Pagamento via: " + formaPagamento);
    }
}