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

' --- Level 2: The Broad Category ---
class FlexibilityWorkout {
  - mobilityScore: int
  + FlexibilityWorkout(durationMinutes: int, mobilityScore: int)
  + recordRangeOfMotion(): void
}

' --- Level 3: The Specializations ---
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
Workout <|-- FlexibilityWorkout
FlexibilityWorkout <|-- MindBodyFlexibility
FlexibilityWorkout <|-- DynamicStretching
MindBodyFlexibility <|-- Yoga
DynamicStretching <|-- GymnasticsWarmup

@enduml