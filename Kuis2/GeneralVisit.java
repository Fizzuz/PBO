package Kuis2;

public class GeneralVisit extends Visit {
    public GeneralVisit(String regNo, int durationMinutes) {
        super(regNo, durationMinutes);
    }

    @Override
    protected String getVisitLabel() {
        return "Umum";
    }

    @Override
    public int calculateCharge() {
        return getDurationMinutes() * 3000;
    }
}
