/**
 * Exibe os dados recebidos pela interface PPay, inclusive quando adaptados de MPay.
 */
public class DemonstracaoPagamento {

    /**
     * Imprime os cinco campos exigidos para demonstrar o contrato PPay.
     *
     * @param pp pagamento disponibilizado como PPay
     */
    public static void testPPay(PPay pp) {
        System.out.println(pp.getCardOwnerName());
        System.out.println(pp.getCustCardNo());
        System.out.println(pp.getCardExpMonthDate());
        System.out.println(pp.getCVVNo());
        System.out.println(pp.getTotalAmount());
    }
}
