# Hospital Patient Priority Management System

**Course:** Data Structures  
**Project:** Individual Term Project – Project 5  
**Programming Language:** Java  
**Library:** Princeton algs4  
**GitHub Repository:** https://github.com/gulifdal/Hospital-Management-System

---

## 1. Introduction and Project Objectives

The Hospital Patient Priority Management System is a Java-based simulation designed to organize patients in a hospital emergency department according to their urgency levels and arrival times.

In emergency departments, patients do not always receive treatment in the order they arrive. Patients with more serious medical conditions should be treated before patients with less urgent conditions. Therefore, a priority queue is useful for managing the treatment order.

The main objective of this project is to demonstrate how different data structures and algorithms can be used to manage patient records and treatment priorities.

The project has the following objectives:

- Register patients and assign urgency levels.
- Organize patients according to urgency and arrival time.
- Select the next patient for treatment using a priority queue.
- Store and search patient records using patient IDs.
- Record treated patients and calculate waiting times.
- Compare a Priority Queue approach with an ordinary FIFO Queue.
- Analyze the performance and complexity of the selected data structures.

The system is an educational simulation and is not intended for real medical use.

## 2. Problem Definition

In a hospital emergency department, patients may arrive with different medical urgency levels. Treating patients only according to their arrival order can cause serious delays for patients who need urgent attention.

A FIFO (First-In, First-Out) Queue processes patients in arrival order. However, this approach does not consider the medical urgency of each patient.

To address this problem, the system uses a Priority Queue. Each patient has an urgency level from 1 to 5, where level 1 represents the highest urgency and level 5 represents the lowest urgency.

When two patients have the same urgency level, the patient who arrived earlier is selected first. Patient ID is used as an additional criterion when urgency and arrival time are equal.

The project also processes the same simulated patient dataset using both FIFO and Priority Queue approaches. Their average and maximum waiting times are calculated for each urgency level.

The main problem addressed by this project is how to organize patient treatment efficiently while considering both urgency and arrival time.

## 3. Functional Requirements

The system provides the following main functions:

### 3.1 Patient Registration

The system allows users to register new patients by entering their names and urgency levels. The urgency level must be between 1 and 5.

### 3.2 Priority Assignment

Each patient receives an urgency level. A lower numerical value represents a higher treatment priority.

### 3.3 Patient Treatment

The system selects the next patient according to urgency level and arrival time. Patients with higher urgency are treated first.

### 3.4 Waiting List Management

The system maintains a waiting list and displays patients according to their treatment priority.

### 3.5 Patient Information Search

Users can search for a patient using the patient's ID and view the available patient information and treatment status.

### 3.6 Treatment History

The system stores treated patients in a Queue and allows users to display the treatment history.

### 3.7 Waiting Time Reports

The system calculates waiting-time statistics for each urgency level, including average and maximum waiting times.

### 3.8 Algorithm Comparison

The system compares the FIFO Queue and Priority Queue approaches using the same simulated patient dataset.

## 4. System Design and UML Class Diagram

The system is designed using object-oriented programming principles. Its main components are separated into classes according to their responsibilities.

The main application consists of the following important classes:

### Main

The `Main` class is the entry point of the application. It displays the interactive console menu and receives user choices. It communicates with the `HospitalDesk` class to perform patient management operations.

### HospitalDesk

The `HospitalDesk` class manages the main operations of the hospital simulation. It registers patients, processes the next patient, displays waiting patients, searches for patient records, and generates reports.

It uses a priority queue for waiting patients, a symbol table for patient lookup, and a FIFO Queue for the treatment history.

### PatientRecord

The `PatientRecord` class represents an individual patient. It stores the patient's ID, full name, urgency level, arrival time, treatment status, and treatment time. It also provides methods for updating treatment status and calculating waiting time.

### TriageOrder

The `TriageOrder` class implements the `Comparator` interface. It compares patients according to three criteria:

1. Urgency level (lower value means higher priority).
2. Arrival time (earlier arrival comes first).
3. Patient ID (used to resolve remaining ties).

The project also contains separate classes for generating and loading patient data, comparing FIFO and Priority Queue policies, measuring performance, and demonstrating individual data structure operations.

The UML class diagrams illustrate the relationships between the main application components and the supporting classes.

**Figure 1. UML Class Diagram of the Main Application**

![Main Application UML Diagram](UML_Main_Application.png)

**Figure 2. UML Diagram of Simulation and Supporting Classes**

![Simulation Classes UML Diagram](UML_Simulation_Examples.png)


## 5. Selected Algorithms and Data Structures

The project uses several data structures from the Princeton algs4 library and Java's Comparator interface.

### 5.1 MinPQ – Minimum Priority Queue

`MinPQ<PatientRecord>` is used to organize patients waiting for treatment.

The priority order is defined by the `TriageOrder` comparator. Patients with lower urgency values are selected first. If two patients have the same urgency level, the earlier arrival is selected.

The binary heap implementation provides the following operation costs:

- Insert: O(log N)
- Remove minimum: O(log N)
- Access minimum: O(1)

This structure is suitable because the system frequently inserts patients and selects the next patient according to priority.

### 5.2 Queue – First-In, First-Out Queue

The `Queue<PatientRecord>` structure is used to store the treatment history and in the FIFO comparison program.

A FIFO Queue processes elements in their arrival order.

Its main operations are:

- Enqueue: O(1)
- Dequeue: O(1)

It provides a simple baseline for comparing ordinary arrival-order processing with priority-based processing.

### 5.3 MaxPQ – Maximum Priority Queue

`MaxPQ` is used in the waiting-time reporting functionality to identify patients with the longest waiting times.

It helps select the largest waiting-time values without changing the original treatment history.

Its insertion and removal operations take O(log N) time.

### 5.4 SeparateChainingHashST – Symbol Table

`SeparateChainingHashST<Integer, PatientRecord>` stores patient records using their unique patient IDs as keys.

It allows the application to search for a patient without scanning the entire collection.

Hash table operations have expected O(1) time complexity, although performance depends on hash distribution and collisions.

### 5.5 Comparator – Patient Ordering

The `TriageOrder` class implements `Comparator<PatientRecord>`.

It defines the order of patients using urgency level, arrival time, and patient ID.

This comparison logic ensures that the priority queue selects patients consistently.

### 5.6 Sorting Algorithm – Insertion Sort

The `Insertion.sort` algorithm is used to sort a copied collection of treated patients for reporting.

Insertion sort has the following time complexities:

- Best case: O(N)
- Average case: O(N²)
- Worst case: O(N²)

The sorting operation is performed on a copy so that the original treatment history remains unchanged.

### 5.7 Independently Implemented Priority Selection

The project also includes a linear minimum-selection example in `PriorityPractice`.

It searches through the remaining patient priorities to find the smallest urgency value, then removes the selected element from the remaining collection.

This demonstrates the basic idea of priority selection without relying on a priority queue implementation.

The selection process requires O(N) time per selection, making it less efficient for repeated operations than a binary heap priority queue.

## 6. Implementation Details

The Hospital Patient Priority Management System was implemented using Java and the Princeton algs4 library. The application follows an object-oriented design in which each class has a specific responsibility.

### 6.1 Main Application

The `Main` class provides the console-based user interface. It displays a menu and allows users to select different patient management operations.

The menu includes:

- Patient registration
- Treatment of the next patient
- Waiting list display
- Patient search
- Treatment history
- Statistical reports
- Exit

### 6.2 PatientRecord Class

The `PatientRecord` class represents a patient in the system.

Each patient record contains:

- Patient ID
- Full name
- Urgency level
- Arrival minute
- Treatment status
- Treatment minute

The `markTreated()` method updates the patient's treatment status and records the treatment time. The `getWaitingMinutes()` method calculates the waiting time for treated patients.

This class keeps patient information and treatment-related operations together.

### 6.3 HospitalDesk Class

The `HospitalDesk` class manages the main application logic.

It uses three main data structures:

- `MinPQ<PatientRecord>` stores patients waiting for treatment.
- `SeparateChainingHashST<Integer, PatientRecord>` stores patient records for ID-based lookup.
- `Queue<PatientRecord>` stores the treatment history.

The class provides methods for registering patients, treating the next patient, displaying the waiting list, searching for patients, and generating reports.

The treatment duration is defined as 10 simulated minutes per patient.

### 6.4 TriageOrder Class

The `TriageOrder` class implements `Comparator<PatientRecord>`.

It compares two patients using urgency level first and arrival time second. Patient ID is used as an additional criterion when the previous values are equal.

This ordering ensures that patients with greater urgency are selected before less urgent patients.

### 6.5 Patient Data Generation and Loading

The `PatientDataGenerator` class generates a simulated dataset containing 100 patient records.

The generated records are stored in the `patients_demo.csv` file. The dataset includes patient IDs, names, urgency levels, and arrival times.

The `PatientDataLoader` class reads the CSV file and converts its rows into `PatientRecord` objects.

This separation makes it possible to use the same dataset in different scheduling experiments.

### 6.6 FIFO and Priority Queue Simulation

The project includes two separate simulation programs for comparing patient scheduling policies.

**ShiftPractice**

This class demonstrates the FIFO policy. Patients are processed in arrival order using an ordinary Queue. Waiting-time statistics are calculated for each urgency level.

**PriorityShiftPractice**

This class demonstrates urgency-based scheduling. It uses an arrival Queue and a minimum Priority Queue. Patients are added to the waiting Priority Queue when they arrive, and the next patient is selected according to the triage comparator.

Both simulations use the same CSV dataset and a 10-minute treatment duration.

### 6.7 Reporting and Supporting Classes

The project contains additional classes that demonstrate and support individual operations:

- `RecordPractice` demonstrates patient record lookup using a symbol table.
- `PriorityPractice` demonstrates linear minimum-priority selection.
- `ReportPractice` demonstrates maximum-priority queue operations and insertion sorting.
- `TreatmentPractice` demonstrates treatment status and repeated treatment attempts.
- `PerformanceComparison` measures Queue and Priority Queue operation times for different input sizes.

These supporting programs are separate entry points and are not all called by the main interactive application.

### 6.8 Input Validation and Error Handling

The application checks patient information during registration. In particular, the urgency level must be within the range from 1 to 5.

The patient record also prevents an already treated patient from being treated again and checks that the treatment minute is not earlier than the arrival minute.

These checks help maintain consistent patient records during the simulation.

## 7. Algorithm Comparison and Complexity Analysis

The project compares two patient scheduling policies: an ordinary FIFO Queue and a Priority Queue.

Both policies process the same simulated dataset containing 100 patients. Each patient requires 10 simulated minutes of treatment.

### 7.1 Waiting Time Comparison

The following table presents the average and maximum waiting times for each urgency level.

| Urgency Level | FIFO Average (minutes) | Priority Queue Average (minutes) | FIFO Maximum (minutes) | Priority Queue Maximum (minutes) |
|---:|---:|---:|---:|---:|
| 1 | 436.17 | 16.17 | 748 | 35 |
| 2 | 372.53 | 220.76 | 716 | 271 |
| 3 | 445.35 | 345.35 | 732 | 387 |
| 4 | 302.26 | 554.89 | 694 | 607 |
| 5 | 360.43 | 776.09 | 754 | 798 |

All waiting-time values are measured in simulated minutes.

### 7.2 Interpretation of Results

The results show that the Priority Queue significantly improves the waiting times of patients with the highest urgency.

For urgency level 1, the average waiting time decreases from 436.17 minutes with FIFO to 16.17 minutes with the Priority Queue.

The maximum waiting time for urgency level 1 also decreases from 748 minutes to 35 minutes.

Patients with lower urgency levels may wait longer under the Priority Queue policy because more urgent patients are treated first. For example, the average waiting time for urgency level 5 increases from 360.43 minutes to 776.09 minutes.

This result demonstrates the main difference between the two scheduling policies:

- FIFO treats patients in arrival order.
- Priority Queue treats patients according to medical urgency and arrival time.

The Priority Queue provides better service priority for critical patients, although patients with lower urgency may experience longer waiting times.

### 7.3 Time Complexity Analysis

The main operations have the following time complexities:

| Data Structure / Operation | Time Complexity |
|---|---|
| FIFO enqueue | O(1) |
| FIFO dequeue | O(1) |
| Binary heap MinPQ insertion | O(log N) |
| Binary heap MinPQ remove minimum | O(log N) |
| MinPQ minimum access | O(1) |
| Hash table lookup | Expected O(1) |
| Insertion sort | O(N²) average and worst case |
| Linear minimum selection | O(N) per selection |

The FIFO Queue provides constant-time insertion and removal operations. However, it does not consider patient urgency.

The Priority Queue requires logarithmic time for insertion and removal because it maintains the heap ordering. This additional cost allows the system to select the most urgent patient efficiently.

### 7.4 Space Complexity

Both scheduling approaches require O(N) space to store patient records.

The Priority Queue approach uses additional storage for the arrival Queue and waiting Priority Queue. The application also maintains a patient lookup table and a treatment history.

The overall storage requirement therefore grows linearly with the number of patients.

## 8. Testing Methodology and Results

The system was tested using the generated CSV dataset and separate Java programs. Testing focused on data loading, patient scheduling, treatment operations, application execution, input validation, and performance measurements.

### 8.1 Test Environment

- Programming language: Java
- Development environment: IntelliJ IDEA
- External library: Princeton algs4
- Dataset: `patients_demo.csv`
- Number of simulated patients: 100
- Treatment duration: 10 simulated minutes per patient
- Operating system: macOS

### 8.2 Test Cases

| Test ID | Test Description | Expected Result |
|---|---|---|
| TC01 | Load the CSV dataset | 100 patient records should be loaded. |
| TC02 | Run the FIFO simulation | Patients should be processed in arrival order and waiting-time statistics should be displayed. |
| TC03 | Run the Priority Queue simulation | Patients should be processed according to urgency and arrival time. |
| TC04 | Run the interactive Main application | The application menu should appear and accept user selections. |
| TC05 | Run performance comparison | Queue and MinPQ operation times should be measured for different input sizes. |
| TC06 | Enter an invalid urgency level | The system should reject values outside the range 1–5. |
| TC07 | Attempt to treat an already treated patient again | The treatment operation should reject the repeated attempt. |

### 8.3 Test Results and Evidence

The following executions were observed during project testing:

- **TC01:** `PatientDataLoader` successfully loaded 100 records from the CSV file.
- **TC02:** `ShiftPractice` completed the FIFO simulation and displayed waiting-time statistics for all five urgency levels.
- **TC03:** `PriorityShiftPractice` completed the Priority Queue simulation and displayed waiting-time statistics for all five urgency levels.
- **TC04:** `Main` was executed and displayed the interactive application menu. Patient registration and menu operations were demonstrated.
- **TC05:** `PerformanceComparison` measured Queue and MinPQ operations using input sizes of 100, 1,000, and 10,000 records, with three trials for each size.
- **TC06:** Invalid urgency input was tested to check the validation of the allowed range.
- **TC07:** The treatment functionality was tested to check that a patient cannot be treated more than once.

Screenshots of the executions and validation checks are included as supporting evidence.

### Screenshot Evidence

The following screenshots document the execution and testing of the Hospital Patient Priority Management System.

**Figure 3. Main Application and Patient Registration**

![Main application and patient registration](evidence/01_Main_Application_Patient_Registration.jpg)

**Figure 4. Patient Treatment Test**

![Patient treatment test](evidence/02_Patient_Treatment_Test.jpg)

**Figure 5. Patient Statistics and Waiting Times**

![Patient statistics and waiting times](evidence/03_Patient_Statistics_and_Waiting_Times.jpg)

**Figure 6. Patient Search Result**

![Patient search result](evidence/04_Patient_Search_Not_Found.jpg)

**Figure 7. Invalid Urgency Validation**

![Invalid urgency validation](evidence/05_Invalid_Urgency_Validation.jpg)

**Figure 8. CSV Loading – 100 Patients**

![CSV loading](evidence/06_CSV_Loading_100_Patients.jpg)

**Figure 9. FIFO Queue Results**

![FIFO Queue results](evidence/07_FIFO_Queue_Results.jpg)

**Figure 10. Priority Queue Results**

![Priority Queue results](evidence/08_Priority_Queue_Results.jpg)

**Figure 11. Valid Patient Registration**

![Valid patient registration](evidence/09_Valid_Patient_Registration.jpg)

**Figure 12. Performance Comparison – Part 1**

![Performance comparison part 1](evidence/10_Performance_Comparison_Part1.jpg)

**Figure 13. Performance Comparison – Part 2**

![Performance comparison part 2](evidence/11_Performance_Comparison_Part2.jpg)

## 9. Performance Evaluation

The performance evaluation compares the execution times of FIFO Queue and Priority Queue operations using different input sizes.

The `PerformanceComparison` program was used to measure operation times with 100, 1,000, and 10,000 integer elements. Each dataset size was tested three times.

### 9.1 Experimental Results

The following table presents the average execution time calculated from three trials.

| Dataset Size | FIFO Queue Average (ns) | Priority Queue Average (ns) |
|---:|---:|---:|
| 100 | 57,041.67 | 87,847.67 |
| 1,000 | 94,916.33 | 286,972.00 |
| 10,000 | 440,152.67 | 1,113,042.00 |

### 9.2 Results Interpretation

The measurements show that FIFO Queue operations were faster than Priority Queue operations in all three tested input sizes.

This result is consistent with their expected operation costs. FIFO Queue insertion and removal take O(1) time, while binary heap Priority Queue insertion and removal take O(log N) time.

As the input size increases, the measured execution time also increases for both structures. The Priority Queue requires additional work to maintain heap order after insertion and removal.

The measurements are experimental results from this particular implementation and environment. They may vary depending on JVM execution, computer workload, and measurement conditions.

The benchmark measures basic integer data structure operations. It is separate from the patient waiting-time comparison presented in Section 7.

### 9.3 Performance Limitations

The experiment uses three trials for each input size. Since the measurements are short and may be affected by JVM warm-up and system activity, the results should be interpreted as an illustrative comparison rather than a universal benchmark.

The experiment demonstrates the practical difference between constant-time FIFO operations and logarithmic-time heap operations.

## 10. Conclusion and Possible Improvements

This project developed a Hospital Patient Priority Management System using Java and the Princeton `algs4` library. The main goal was to manage patients according to their urgency levels and compare a FIFO Queue with a Priority Queue.

The implementation demonstrates how different data structures affect patient processing. The simulation results showed that the Priority Queue significantly reduced waiting times for the most urgent patients. For example, the average waiting time for urgency level 1 decreased from 436.17 minutes with FIFO to 16.17 minutes with the Priority Queue.

However, patients with lower urgency levels experienced longer waiting times in the priority-based system. This demonstrates the trade-off between prioritizing critical patients and providing balanced waiting times for everyone.

The project also used a Hash Table for patient lookup, a Queue for storing treated patients, sorting algorithms for report generation, and a binary heap-based Priority Queue for patient selection.

Possible future improvements include:

- Adding a graphical user interface.
- Storing patient records in a database.
- Supporting multiple doctors and treatment rooms.
- Improving the simulation with more realistic arrival and treatment times.
- Adding a mechanism to prevent low-urgency patients from waiting indefinitely.

In conclusion, the project provided practical experience with data structures, algorithms, object-oriented programming, testing, and performance analysis.

## 11. References

1. International Balkan University. (2026). *Data Structures Individual Term Project 2026–2027* [Course project instructions].

2. Sedgewick, R., & Wayne, K. (2011). *Algorithms* (4th ed.). Addison-Wesley.

3. Princeton University. (n.d.). *Algorithms, 4th Edition: Java Algorithms and Clients*. https://algs4.cs.princeton.edu/code/