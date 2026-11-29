# Hospital Management System
Java Collections Framework PBL project. A console application for patient and doctor management, appointment scheduling, FIFO consultation queues, billing and statistics.

## Run
Install JDK 17 or newer. From the project root:
```
javac -d out src/*.java
java -cp out Main
```
In VS Code, open src/Main.java and run main with the Java extension installed.

## Collections
ArrayList stores records; HashMap indexes patients and doctors; HashSet checks unique IDs; Queue backed by LinkedList manages FIFO consultation; LinkedHashMap stores appointments; Comparator sorts patients by name.

## Algorithm
Read menu choice, validate input and referenced IDs, execute collection operation, display result, repeat until exit. Appointments reject exact matching doctor or patient time slots. Billing uses BigDecimal for decimal currency.

## Limitations
Records exist only in memory and disappear on exit. No authentication, database, GUI, or clinical use. Appointment conflict checks use exact start times only. Use fictional data only.

## Repository and contributions
Add your actual GitHub URL and team contributions after uploading. See docs/TeamContributions.md. Capture your own screenshots for the review.
