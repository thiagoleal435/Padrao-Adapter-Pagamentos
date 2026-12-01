/**
 * Demonstra como um cliente MPay pode consultar os dados de um provedor PPay.
 */
public class DemonstracaoPagamento {

    /**
     * Adapta o provedor recebido e exibe dados não sensíveis do pagamento.
     *
     * @param pp implementação PPay fornecida pelo provedor
     */
    public static void testPPay(PPay pp) {
        MPay pagamento = new Adapter(pp);

        System.out.println("Titular: " + pagamento.getCustomerName());
        System.out.println("Validade: "
                + pagamento.getCardExpMonth() + "/" + pagamento.getCardExpYear());
        System.out.println("Valor: " + pagamento.getAmount());
    }
}
