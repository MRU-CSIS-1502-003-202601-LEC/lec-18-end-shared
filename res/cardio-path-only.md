@startuml
skinparam classAttributeIconSize 0
 
    ' Level 1 (L1) of our hierarchy
    class Workout {
        -duration: Duration
        -caloriesBurned: double

        +Workout(dur: Duration, cal: double)

        +start(): void
        +getSummary(): String
    }

    
    ' Level 2 (L2) of our hierarchy
    Workout <|-- CardioWorkout

    class CardioWorkout {
        -avgHeartRate: double

        +CardioWorkout(dur: Duration, cal: double, hr: double)

        +displayIntensity(): void
    }



    ' Level 3 (L3) of our hierarchy
    CardioWorkout <|-- OutdoorCardio
    CardioWorkout <|-- IndoorCardio


    class OutdoorCardio {
        -distance: int
        -location: GPSReading

        +OutdoorCardio(dur: Duration, cal: double, hr: double, dist: int, location: GPSReading)

        +calculatePace(): double
    }


    ' L4 (The Leaves) 
    OutdoorCardio <|-- Marathon
    OutdoorCardio <|-- TrailHike
    IndoorCardio <|-- RowingMachine
    IndoorCardio <|-- PelotonRace

    class TrailHike {
        -elevationGain : double

        +TrailHike(dur: Duration, cal: double, hr: double, dist: int, location: GPSReading, gain: double)

        +calculatedGrade(): double
    }

    class RowingMachine {
        -strokesPerMinute : int

        +calculatedSplitPer500m(): double
    }

 


@enduml