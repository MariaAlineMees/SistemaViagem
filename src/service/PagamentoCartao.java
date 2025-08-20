package service;

public class PagamentoCartao implements Pagamento{
    private double taxa = 0.05;

    @Override
    public void processarPagamento(double valor) {
        double valorFinal = valor + (valor * taxa);
        System.out.println("Pagamento com cartão: R$" + valorFinal);
    }
}
