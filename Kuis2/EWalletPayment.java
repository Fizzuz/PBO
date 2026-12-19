package Kuis2;

public class EWalletPayment implements PaymentMethod {
    private static final int ADMIN_FEE = 1000;

    @Override
    public String getName() {
        return "E-Wallet";
    }

    @Override
    public int charge(int amount) {
        return amount + ADMIN_FEE;
    }
}
