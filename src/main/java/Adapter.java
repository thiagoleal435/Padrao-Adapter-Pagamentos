import java.util.Objects;

/**
 * Adapta um provedor PPay ao contrato MPay sem alterar a implementação externa.
 *
 * A validade no formato PPay deve ser MM/AAAA. Como MPay separa os campos,
 * cada alteração de mês ou ano preserva a outra parte da validade existente.
 */
public class Adapter implements MPay {

    private final PPay ppay;

    public Adapter(PPay ppay) {
        this.ppay = Objects.requireNonNull(ppay, "O provedor PPay não pode ser nulo.");
    }

    @Override
    public String getCreditCardNo() {
        return ppay.getCustCardNo();
    }

    @Override
    public String getCustomerName() {
        return ppay.getCardOwnerName();
    }

    @Override
    public String getCardExpMonth() {
        return getExpiryParts()[0];
    }

    @Override
    public String getCardExpYear() {
        return getExpiryParts()[1];
    }

    @Override
    public Short getCardCVVNo() {
        Integer cvv = ppay.getCVVNo();
        if (cvv == null) {
            return null;
        }
        if (cvv < Short.MIN_VALUE || cvv > Short.MAX_VALUE) {
            throw new IllegalArgumentException("O CVV não cabe no tipo Short do contrato MPay.");
        }
        return cvv.shortValue();
    }

    @Override
    public Double getAmount() {
        return ppay.getTotalAmount();
    }

    @Override
    public void setCreditCardNo(String creditCardNo) {
        ppay.setCustCardNo(creditCardNo);
    }

    @Override
    public void setCustomerName(String customerName) {
        ppay.setCardOwnerName(customerName);
    }

    @Override
    public void setCardExpMonth(String cardExpMonth) {
        validateMonth(cardExpMonth);
        String[] parts = getExpiryParts();
        ppay.setCardExpMonthDate(cardExpMonth + "/" + parts[1]);
    }

    @Override
    public void setCardExpYear(String cardExpYear) {
        validateYear(cardExpYear);
        String[] parts = getExpiryParts();
        ppay.setCardExpMonthDate(parts[0] + "/" + cardExpYear);
    }

    @Override
    public void setCardCVVNo(Short cardCVVNo) {
        ppay.setCVVNo(cardCVVNo == null ? null : cardCVVNo.intValue());
    }

    @Override
    public void setAmount(Double amount) {
        ppay.setTotalAmount(amount);
    }

    private String[] getExpiryParts() {
        String expiry = ppay.getCardExpMonthDate();
        if (expiry == null || !expiry.matches("(0[1-9]|1[0-2])/\\d{4}")) {
            throw new IllegalStateException(
                    "A validade PPay deve estar preenchida no formato MM/AAAA.");
        }
        return expiry.split("/");
    }

    private void validateMonth(String month) {
        if (month == null || !month.matches("(0[1-9]|1[0-2])")) {
            throw new IllegalArgumentException("O mês de validade deve estar entre 01 e 12.");
        }
    }

    private void validateYear(String year) {
        if (year == null || !year.matches("\\d{4}")) {
            throw new IllegalArgumentException("O ano de validade deve conter quatro dígitos.");
        }
    }
}
