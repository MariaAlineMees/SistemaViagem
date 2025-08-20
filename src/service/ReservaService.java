package service;

import model.Reserva;

public class ReservaService {
    public void registrarReserva(Reserva reserva) {
        System.out.println("Reserva registrada para " + reserva.getCliente().getNome() + " para " + reserva.getDestino().getCidade());
    }
}
