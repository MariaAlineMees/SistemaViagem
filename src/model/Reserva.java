package model;

public class Reserva {
    private Cliente cliente;
    private Destino destino;

    public Reserva(Cliente cliente, Destino destino) {
        this.cliente = cliente;
        this.destino = destino;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Destino getDestino() {
        return destino;
    }
}
