package main;

import java.time.Duration;

/**
 * In the name of all that is holy, don't write code like this.
 * This is an example of an anti-pattern known as a "God Class" or "The Blob".
 * It tries to be everything to everyone and winds up being nothing to everyone.
 */
public class ReallyBadWorkout {
    // General state used by everyone.
    private Duration duration;
    private double caloriesBurned;

    // State that's shared by *some* workouts.
    private int avgHeartRate;
    private String targetMuscle;
    private boolean isGuided;
    private double distanceKm;
    private String machineBrand;
    private double cableResistance;
    private String instructorName;

    // State that only applies to specific workouts.
    private int bibNumber;
    private double elevationGain;
    private int strokesPerMin;
    private int leaderboardRank;
    private String yogaStyle;
    private String attachmentType;

    public ReallyBadWorkout() {
        // How would we set our instance variables here?
        // What values would we use?
        // Does this kind of constructor make sense?
    }

    public ReallyBadWorkout(Duration duration, double caloriesBurned) {
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        // This constructor makes a bit more sense, since the incoming parameters
        // can be used by any workout. But we're back to initializing the
        // rest confusingly.
    }

    public String getSummary() {
        String summary = "Time: " + duration.toMinutes() + " mins";

        // Need to check each a bunch of instance variables to try and figure
        // out what kind of workout we're dealing with! Ugh.
        if (avgHeartRate > 0)
            summary += " | HR: " + avgHeartRate;
        if (distanceKm > 0)
            summary += " | Dist: " + distanceKm;
        if (bibNumber > 0)
            summary += " | Bib #: " + bibNumber;
        if (yogaStyle != null)
            summary += " | Style: " + yogaStyle;

        return summary;
    }

    public double calculatePace() {
        return distanceKm / (duration.toMinutes() / 60);
        // This only makes sense for a few of our workouts...it'll blow up
        // in a lot of cases if we accidentally use it in our code in the
        // wrong workout!
    }

}
