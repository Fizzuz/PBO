package Kuis2;

public class MainBagian1 {
   public static void main(String[] args) {
        ClinicCounter counter = new ClinicCounter();
        counter.addVisit(new GeneralVisit("RJ-001", 10));
        counter.addVisit(new SpecialistVisit("SP-001", 20, 200000));
        counter.addVisit(new HomeVisit("HV-001", 6));
        counter.addVisit(new HomeVisit("HV-002", 30));

        counter.printAll();
        counter.printScheduleReport();
        System.out.println("Total biaya kunjungan: Rp" + counter.getTotalFee());
        System.out.println("Total klaim asuransi: Rp" + counter.getTotalClaim());
    }
} 
