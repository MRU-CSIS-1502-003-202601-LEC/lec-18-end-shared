package main;

public class FlexibilityWorkout extends Workout {

    private int mobilityScore;

    public FlexibilityWorkout(int durationMinutes, int mobilityScore) {
        super(durationMinutes);
        this.mobilityScore = mobilityScore;
    }

    public String toString() {
        return String.format("%d | %d", mobilityScore, getAvgHeartRate());
    }
}
