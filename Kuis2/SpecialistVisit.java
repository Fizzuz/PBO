package Kuis2;

public class SpecialistVisit extends Visit implements Schedulable, InsuranceClaimable {
    private final int medicineCost;

    public SpecialistVisit(String regNo, int durationMinutes, int medicineCost) {
        super(regNo, durationMinutes);
        this.medicineCost = medicineCost;
    }

    @Override
    protected String getVisitLabel() {
        return "Spesialis";
    }

    @Override
    protected int getMemberDiscountPercent() {
        return 10;
    }

    @Override
    public int calculateCharge() {
        return (getDurationMinutes() * 8000) + 50000;
    }

    @Override
    public String getScheduleNote() {
        return getRegNo() + ": jadwal kontrol 7 hari lagi";
    }

    @Override
    public int getClaimAmount() {
        return medicineCost / 2;
    }
}
