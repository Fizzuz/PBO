package Kuis2;

public abstract class Visit {
    private final String regNo;
    private final int durationMinutes;

    protected Visit(String regNo, int durationMinutes) {
        this.regNo = regNo;
        this.durationMinutes = durationMinutes;
    }

    public String getRegNo() {
        return regNo;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    protected abstract String getVisitLabel();

    protected int getMemberDiscountPercent() {
        return 0;
    }

    public int calculateMemberDiscount() {
        return (calculateCharge() * getMemberDiscountPercent()) / 100;
    }

    public abstract int calculateCharge();

    public String getInfo() {
        return "[" + getVisitLabel() + "] " + regNo + " | " + durationMinutes
                + " menit | Biaya: Rp" + calculateCharge();
    }
}