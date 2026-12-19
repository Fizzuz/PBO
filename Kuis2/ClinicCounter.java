package Kuis2;

public class ClinicCounter {
    private Visit[] items = new Visit[10];
    private int count = 0;

    public void addVisit(Visit item) {
        items[count] = item;
        count++;
    }

    public int getTotalFee() {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += items[i].calculateCharge();
        }
        return total;
    }

    public void printAll() {
        System.out.println("=== Daftar Kunjungan ===");
        for (int i = 0; i < count; i++) {
            System.out.println(items[i].getInfo());
        }
    }

    public void printScheduleReport() {
        System.out.println("=== Laporan Jadwal ===");
        for (int i = 0; i < count; i++) {
            if (items[i] instanceof Schedulable schedulable) {
                System.out.println(schedulable.getScheduleNote());
            }
        }
    }

    public int getTotalClaim() {
        int totalClaim = 0;
        for (int i = 0; i < count; i++) {
            if (items[i] instanceof InsuranceClaimable claimable) {
                totalClaim += claimable.getClaimAmount();
            }
        }
        return totalClaim;
    }

    public int checkout(PaymentMethod method) {
        return method.charge(getTotalFee());
    }

    public int getMemberDiscount(Visit item) {
        return item.calculateMemberDiscount();
    }
}
