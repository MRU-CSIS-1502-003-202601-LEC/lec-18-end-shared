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
    Workout <|-- StrengthWorkout
    Workout <|-- FlexibilityWorkout


    class CardioWorkout {
        -avgHeartRate: double

        +CardioWorkout(dur: Duration, cal: double, hr: double)

        +displayIntensity(): void
    }

    class StrengthWorkout {
        -targetMuscleGroups: ArrayList<Muscle>

        +StrengthWorkout(dur: Duration, cal: double, mGrps: ArrayList<Muscle>)

        +startRestTimer(): void
    }

    class FlexibilityWorkout {
        -isGuided: boolean

        +FlexibilityWorkout(dur: Duration, cal: double, isGuided: boolean)
    }

    ' Level 3 (L3) of our hierarchy
    CardioWorkout <|-- OutdoorCardio
    CardioWorkout <|-- IndoorCardio
    StrengthWorkout <|-- MachineWeights
    StrengthWorkout <|-- BodyWeight
    StrengthWorkout <|-- FreeWeights
    FlexibilityWorkout <|-- StudioSession

    class OutdoorCardio {
        -distance: int
        -location: GPSReading

        +OutdoorCardio(dur: Duration, cal: double, hr: double, dist: int, location: GPSReading)

        +calculatePace(): double
    }

    class MachineWeights {
        -weightSetting: int
        -machineName: String

        +displaySafetyWarning(): void
    }

    class StudioSession {
        -instructor: String

        +recordAttenance(): void
    }

    ' L4 (The Leaves) 
    OutdoorCardio <|-- Marathon
    OutdoorCardio <|-- TrailHike
    IndoorCardio <|-- RowingMachine
    IndoorCardio <|-- PelotonRace
    MachineWeights <|-- CableMachine
    StudioSession <|-- Yoga

    class TrailHike {
        -elevationGain : double

        +TrailHike(dur: Duration, cal: double, hr: double, dist: int, location: GPSReading, gain: double)

        +calculatedGrade(): double
    }

    class RowingMachine {
        -strokesPerMinute : int

        +calculatedSplitPer500m(): double
    }

    class Yoga {
        -yogaStyle : String

        +startMeditationTimer(): void
    }


@enduml