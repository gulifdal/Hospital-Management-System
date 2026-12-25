# Hospital Patient Priority Management System

> Learning/reference project. Adapt this README to your independently
> implemented project, replace the placeholders, and describe your own
> implementation and measurements accurately before submission.

## Overview

This educational simulation registers patients, selects patients by urgency
and arrival time, looks up patient records, and reports waiting times.
Urgency ranges from 1 (highest) to 5 (lowest). The reference model assumes
a single treatment station and a fixed 10-minute service time. It is not
a clinical triage tool.

## Requirements

- Java JDK (reference examples tested with Temurin JDK 25; specify your tested version)
- IntelliJ IDEA or another Java IDE
- Princeton algs4 library: https://algs4.cs.princeton.edu/code/

## Project layout

    HospitalManagement/
      src/
        hospital/
          Main.java
          HospitalDesk.java
          PatientRecord.java
          TriageOrder.java
          PatientDataGenerator.java
          PatientDataLoader.java
          ShiftPractice.java
          PriorityShiftPractice.java
          PerformanceComparison.java
          RecordPractice.java
          PriorityPractice.java
          ReportPractice.java
          TreatmentPractice.java
      lib/
        algs4.jar
      patients_demo.csv
      README.md
      docs/
        [your technical report with UML]
      tests/
        [your test instructions and actual results]

The Practice classes are reference learning examples. The two shift
examples run the comparison separately from the interactive application.
Update the structure above to reflect your final implementation.

## Installation and execution

1. Open or create a Java project in IntelliJ IDEA and configure the JDK.
2. Mark `src` as a Sources Root and place the Java files in the
   `hospital` package.
3. Obtain `algs4.jar` from the official Princeton source. Place it in
   `lib` and add it as a module dependency (Add as Library).
4. Open `src/hospital/Main.java` and run its main method.
5. For CSV programs, set the working directory to the project root.

## Interactive menu

| Input | Function |
|---|---|
| 1 | Register patient |
| 2 | Treat next patient |
| 3 | View waiting patients |
| 4 | Find patient |
| 5 | View treatment history |
| 6 | View statistics and waiting-time reports |
| 0 | Exit |

## Running the reference comparisons

- `PatientDataGenerator`: produces the reference CSV (overwrites it
  if it already exists).
- `PatientDataLoader`: checks the record count.
- `ShiftPractice`: FIFO policy.
- `PriorityShiftPractice`: urgency-first queue policy.
- `PerformanceComparison`: basic integer queue-operation timing.

Both shift examples should use the same CSV and treatment duration.
The reference CSV contains 100 simulated, chronologically ordered
records with the columns ID, Name, Urgency, Arrival.

## Independent implementation

[Describe the core algorithm you personally implemented from scratch.
Identify its file and method, explain your decisions, and distinguish
your code from the algs4 library and other sources.]

## Testing

[Link to your test instructions and actual results. Include at least
five meaningful normal and edge cases, different input sizes, measured
execution times, and evidence of execution.]

## Repository

[Insert your individual GitHub repository URL.]

## References

- Princeton Algorithms, 4th Edition: https://algs4.cs.princeton.edu/code/
- Data Structures Individual Term Project assignment brief
- [List additional sources and assistance actually used.]
