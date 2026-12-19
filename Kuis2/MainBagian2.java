package Kuis2;

public class MainBagian2 {
    public static void main(String[] args) {
        Visit[] items = {
            new GeneralVisit("RJ-001", 10),
            new SpecialistVisit("SP-001", 20, 200000),
            new HomeVisit("HV-001", 6),
            new TeleVisit("TL-001", 15)
        };
        PaymentMethod[] methods = { new CashPayment(), new EWalletPayment() };

        ClinicCounter counter = new ClinicCounter();
        for (Visit item : items) {
            counter.addVisit(item);
        }

        counter.printAll();
        System.out.println("Total: Rp" + counter.getTotalFee());

        for (Visit item : items) {
            System.out.println("Diskon member " + item.getRegNo() + ": Rp"
                    + counter.getMemberDiscount(item));
        }

        for (PaymentMethod m : methods) {
            System.out.println(m.getName() + ": Rp" + counter.checkout(m));
        }
    }
}
