package service;

import model.Cliente;
import model.Destino;

public class EmailService {
    public void enviarEmail(Cliente cliente, Destino destino) {
        System.out.println("Email enviado para " + cliente.getEmail() + " confirmando a viagem para " + destino.getCidade());
    }
}
