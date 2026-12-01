/**
 * Inicializa dados fictícios MPay, adapta-os para PPay e executa a demonstração.
 */
public class Main {

    public static void main(String[] args) {
        MPay pagamentoLegado = new MpayImpl();
        pagamentoLegado.setCreditCardNo("0000000000000000");
        pagamentoLegado.setCustomerName("Cliente de exemplo");
        pagamentoLegado.setCardExpMonth("12");
        pagamentoLegado.setCardExpYear("2030");
        pagamentoLegado.setCardCVVNo((short) 123);
        pagamentoLegado.setAmount(49.90);

        PPay pagamentoAdaptado = new Adapter(pagamentoLegado);
        DemonstracaoPagamento.testPPay(pagamentoAdaptado);
    }
}
