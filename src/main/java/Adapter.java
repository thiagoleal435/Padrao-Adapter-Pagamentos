import java.util.Objects;

/**
 * Adapta a interface legada MPay à interface PPay exigida pelo novo provedor.
 */
public class Adapter implements PPay {

    private final MPay mpay;

    public Adapter(MPay mpay) {
        this.mpay = Objects.requireNonNull(mpay, "O pagamento MPay não pode ser nulo.");
    }

    @Override
    public String getCustCardNo() {
        return mpay.getCreditCardNo();
    }

    @Override
    public String getCardOwnerName() {
        return mpay.getCustomerName();
    }

    @Override
    public String getCardExpMonthDate() {
        String[] parts = getExpiryParts();
        return parts[0] + "/" + parts[1];
    }

    @Override
    public Integer getCVVNo() {
        Short cvv = mpay.getCardCVVNo();
        return cvv == null ? null : cvv.intValue();
    }

    @Override
    public Double getTotalAmount() {
        return mpay.getAmount();
    }

    @Override
    public void setCustCardNo(String custCardNo) {
        mpay.setCreditCardNo(custCardNo);
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        mpay.setCustomerName(cardOwnerName);
    }

    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        if (cardExpMonthDate == null
                || !cardExpMonthDate.matches("(0[1-9]|1[0-2])/\\d{4}")) {
            throw new IllegalArgumentException(
                    "A validade deve estar no formato MM/AAAA.");
        }

        String[] parts = cardExpMonthDate.split("/");
        mpay.setCardExpMonth(parts[0]);
        mpay.setCardExpYear(parts[1]);
    }

    @Override
    public void setCVVNo(Integer cvv) {
        if (cvv == null) {
            mpay.setCardCVVNo(null);
            return;
        }
        if (cvv < Short.MIN_VALUE || cvv > Short.MAX_VALUE) {
            throw new IllegalArgumentException("O CVV não cabe no tipo Short do contrato MPay.");
        }
        mpay.setCardCVVNo(cvv.shortValue());
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        mpay.setAmount(totalAmount);
    }

    private String[] getExpiryParts() {
        String month = mpay.getCardExpMonth();
        String year = mpay.getCardExpYear();
        if (month == null || !month.matches("(0[1-9]|1[0-2])")
                || year == null || !year.matches("\\d{4}")) {
            throw new IllegalStateException(
                    "A validade MPay deve conter mês válido e ano com quatro dígitos.");
        }
        return new String[]{month, year};
    }
}
