package Practice.LLD.entity;

public record RefundDetails(String cardNumber, double amount) {

    public String getMaskedCardNumber() {
        if (cardNumber == null || cardNumber.isEmpty()) {
            return "N/A";
        }
        if (cardNumber.length() < 4) {
            return cardNumber;
        }
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
