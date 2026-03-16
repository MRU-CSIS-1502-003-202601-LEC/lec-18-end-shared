@startuml
skinparam classAttributeIconSize 0
skinparam monochrome true
skinparam shadowing false

' --- Level 1: The Root ---
class Workout {
  - durationMinutes: int
  - caloriesBurned: double
  - averageHeartRate: int
  + Workout(durationMinutes: int)
  + start(): void
  + stop(): void
  + calculateMetrics(): void
}

' --- Level 2: The Broad Categories ---
class CardioWorkout {
  - oxygenConsumptionVO2: double
  + CardioWorkout(durationMinutes: int, oxygenConsumptionVO2: double)
  + trackEndurance(): void
}

class StrengthWorkout {
  - totalVolumeKg: double
  + StrengthWorkout(durationMinutes: int, totalVolumeKg: double)
  + calculateMaxLoad(): void
}

class FlexibilityWorkout {
  - mobilityScore: int
  + FlexibilityWorkout(durationMinutes: int, mobilityScore: int)
  + recordRangeOfMotion(): void
}

' --- Level 3: The Environment/Equipment Specializations ---
class OutdoorCardio {
  - gpsRoute: String
  - elevationGainMeters: double
  + OutdoorCardio(durationMinutes: int, vo2: double, gpsRoute: String, elevation: double)
  + mapRoute(): void
}

class IndoorCardio {
  - resistanceLevel: int
  + IndoorCardio(durationMinutes: int, vo2: double, resistanceLevel: int)
  + syncWithEquipment(): void
}

class MachineStrength {
  - targetMuscleGroup: String
  + MachineStrength(durationMinutes: int, totalVolumeKg: double, targetMuscleGroup: String)
  + adjustPulleyRatio(): void
}

class FreeWeightStrength {
  - requiresSpotter: boolean
  + FreeWeightStrength(durationMinutes: int, totalVolumeKg: double, requiresSpotter: boolean)
  + logBarbellWeight(): void
}

class MindBodyFlexibility {
  - flowSequence: String
  + MindBodyFlexibility(durationMinutes: int, mobilityScore: int, flowSequence: String)
  + startBreathingExercise(): void
}

class DynamicStretching {
  - activeRestSeconds: int
  + DynamicStretching(durationMinutes: int, mobilityScore: int, activeRestSeconds: int)
  + performPlyometricBound(): void
}

' --- Level 4: The Specific Leaves ---
class Marathon {
  - bibNumber: int
  + Marathon(...)
  + recordPacePerKm(): void
}

class TrailHiking {
  - trailDifficulty: String
  + TrailHiking(...)
  + logTerrainType(): void
}

class Peloton {
  - leaderboardName: String
  + Peloton(...)
  + connectToLiveClass(): void
}

class RowingMachine {
  - strokesPerMinute: int
  + RowingMachine(...)
  + calculateSplitTime(): void
}

class CableMachine {
  - attachmentType: String
  + CableMachine(...)
  + selectWeightStack(): void
}

class KettlebellCircuit {
  - kettlebellWeightKg: int
  + KettlebellCircuit(...)
  + performSwing(): void
}

class Yoga {
  - isHotYoga: boolean
  + Yoga(...)
  + holdPose(): void
}

class GymnasticsWarmup {
  - requiresMat: boolean
  + GymnasticsWarmup(...)
  + practiceTumbling(): void
}

' --- Inheritance Relationships ---
Workout <|-- CardioWorkout
Workout <|-- StrengthWorkout
Workout <|-- FlexibilityWorkout

CardioWorkout <|-- OutdoorCardio
CardioWorkout <|-- IndoorCardio

StrengthWorkout <|-- MachineStrength
StrengthWorkout <|-- FreeWeightStrength

FlexibilityWorkout <|-- MindBodyFlexibility
FlexibilityWorkout <|-- DynamicStretching

OutdoorCardio <|-- Marathon
OutdoorCardio <|-- TrailHiking

IndoorCardio <|-- Peloton
IndoorCardio <|-- RowingMachine

MachineStrength <|-- CableMachine
FreeWeightStrength <|-- KettlebellCircuit

MindBodyFlexibility <|-- Yoga
DynamicStretching <|-- GymnasticsWarmup

@enduml