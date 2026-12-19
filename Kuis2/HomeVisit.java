package Kuis2;

public class HomeVisit extends Visit implements Schedulable {
    public HomeVisit(String regNo, int durationMinutes) {
        super(regNo, durationMinutes);
    }

    @Override
    protected String getVisitLabel() {
        return "Kunjungan Rumah";
    }

    @Override
    protected int getMemberDiscountPercent() {
        return 5;
    }

    @Override
    public int calculateCharge() {
        int rawCharge = getDurationMinutes() * 5000;
        return Math.max(rawCharge, 75000);
    }

    @Override
    public String getScheduleNote() {
        return getRegNo() + ": dokter menuju lokasi pasien";
    }
}
