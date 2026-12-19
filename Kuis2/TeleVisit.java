package Kuis2;

public class TeleVisit extends Visit implements Schedulable {
    public TeleVisit(String regNo, int durationMinutes) {
        super(regNo, durationMinutes);
    }

    @Override
    protected String getVisitLabel() {
        return "Telekonsultasi";
    }

    @Override
    protected int getMemberDiscountPercent() {
        return 15;
    }

    @Override
    public int calculateCharge() {
        return (getDurationMinutes() * 2000) + 5000;
    }

    @Override
    public String getScheduleNote() {
        return getRegNo() + ": tautan konsultasi sudah dikirim";
    }
}
