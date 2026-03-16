package main;

public class Workout {

    private int durationMinutes;
    private double caloriesBurned;
    private int avgHeartRate;

    public Workout(int durationMinutes) {
        this.durationMinutes = durationMinutes;
        // other 2 instance vars initialized some other way
    }

    public int getAvgHeartRate() {
        return avgHeartRate;
    }

}
