/**
 * Ponto de entrada que executa a demonstração com um provedor PPay fictício.
 */
public class Main {

    public static void main(String[] args) {
        DemonstracaoPagamento.testPPay(new PPayExemplo());
    }

    /**
     * Fornece valores demonstrativos sem usar dados reais de pagamento.
     */
    private static class PPayExemplo implements PPay {

        private String numeroCartao = "0000000000000000";
        private String titular = "Cliente de exemplo";
        private String validade = "12/2030";
        private Integer cvv = 123;
        private Double valor = 49.90;

        @Override
        public String getCustCardNo() {
            return numeroCartao;
        }

        @Override
        public String getCardOwnerName() {
            return titular;
        }

        @Override
        public String getCardExpMonthDate() {
            return validade;
        }

        @Override
        public Integer getCVVNo() {
            return cvv;
        }

        @Override
        public Double getTotalAmount() {
            return valor;
        }

        @Override
        public void setCustCardNo(String custCardNo) {
            numeroCartao = custCardNo;
        }

        @Override
        public void setCardOwnerName(String cardOwnerName) {
            titular = cardOwnerName;
        }

        @Override
        public void setCardExpMonthDate(String cardExpMonthDate) {
            validade = cardExpMonthDate;
        }

        @Override
        public void setCVVNo(Integer cVVNo) {
            cvv = cVVNo;
        }

        @Override
        public void setTotalAmount(Double totalAmount) {
            valor = totalAmount;
        }
    }
}
