package controller;

import model.Cliente;
import model.Destino;
import model.Reserva;
import service.*;
import view.AgenciaView;

public class AgenciaController {
    private EmailService emailService;
    private ReservaService reservaService;
    private AgenciaView agenciaView;

    public AgenciaController() {
        emailService = new EmailService();
        reservaService = new ReservaService();
        agenciaView = new AgenciaView();
    }

    public void iniciarAgencia() {

        Cliente cliente1 = new Cliente("Aline", "123456789", "aline@email.com");
        Cliente cliente2 = new Cliente("Bruno", "987654321", "bruno@email.com");
        Cliente cliente3 = new Cliente("Carla", "456789123", "carla@email.com");
        Cliente cliente4 = new Cliente("Daniel", "321654987", "daniel@email.com");
        Cliente cliente5 = new Cliente("Fernanda", "654987321", "fernanda@email.com");
        Cliente cliente6 = new Cliente("Gustavo", "789123456", "gustavo@email.com");


        int opcaoCliente = agenciaView.mostrarMenuClientes();
        Cliente cliente = switch (opcaoCliente) {
            case 1 -> cliente1;
            case 2 -> cliente2;
            case 3 -> cliente3;
            case 4 -> cliente4;
            case 5 -> cliente5;
            case 6 -> cliente6;
            default -> null;
        };

        if (cliente == null) {
            agenciaView.mostrarMensagem("Opção de cliente inválida.");
            return;
        }


        Destino destino1 = new Destino("Rio de Janeiro", "Rio de Janeiro", "Brasil", 1000.0);
        Destino destino2 = new Destino("São Paulo", "São Paulo", "Brasil", 2000.0);
        Destino destino3 = new Destino("Salvador", "Bahia", "Brasil", 3000.0);
        Destino destino4 = new Destino("Paris", "Île-de-France", "França", 8000.0);
        Destino destino5 = new Destino("Nova York", "Nova York", "Estados Unidos", 9000.0);
        Destino destino6 = new Destino("Tóquio", "Kantō", "Japão", 10000.0);

        int opcaoDestino = agenciaView.mostrarMenuDestinos();
        Destino destinoEscolhido = switch (opcaoDestino) {
            case 1 -> destino1;
            case 2 -> destino2;
            case 3 -> destino3;
            case 4 -> destino4;
            case 5 -> destino5;
            case 6 -> destino6;
            default -> null;
        };

        if (destinoEscolhido == null) {
            agenciaView.mostrarMensagem("Opção de destino inválida.");
            return;
        }

        agenciaView.mostrarMensagem("Você escolheu " + destinoEscolhido.getCidade() +
                ". O valor da viagem é R$ " + destinoEscolhido.getPreco());



        int opcaoPagamento = agenciaView.mostrarMenuPagamento();
        Pagamento pagamento = switch (opcaoPagamento) {
            case 1 -> new PagamentoCartao();
            case 2 -> new PagamentoPix();
            default -> null;
        };

        if (pagamento == null) {
            agenciaView.mostrarMensagem("Forma de pagamento inválida.");
            return;
        }

        Reserva reserva = new Reserva(cliente, destinoEscolhido);
        pagamento.processarPagamento(destinoEscolhido.getPreco());
        reservaService.registrarReserva(reserva);
        emailService.enviarEmail(cliente, destinoEscolhido);

        String formaPagamento = (pagamento instanceof PagamentoCartao) ? "Cartão" : "Pix";
        agenciaView.mostrarConfirmacao(cliente.getNome(), destinoEscolhido.getCidade(), formaPagamento);
    }
}