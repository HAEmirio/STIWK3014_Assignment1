# University Course Registration System (STIWK3014)

This is my individual assignment for STIWK3014 Real-Time Programming at Universiti Utara Malaysia (UUM). It is a Java program that models a university course registration system using concurrent collections and parallel streams.

## Files

- UniversityCourseRegistration.java: Main program covering Tasks 1 to 5.

## How to Run

Make sure you have Java installed (tested on OpenJDK 17; works on Java 8+ if you compile with javac).

```bash
javac UniversityCourseRegistration.java
java UniversityCourseRegistration
```

On Java 11+, you can also run it directly without compiling first:

```bash
java UniversityCourseRegistration.java
```

## What Each Task Does

1. Task 1: Concurrent List (CopyOnWriteArrayList): Adds 55 course registration records, prints them all along with the total count, checks if specific courses exist, and gets the entry at index 10.
2. Task 2: Concurrent Set (ConcurrentHashMap.newKeySet()): Adds 8 course codes, tries adding a few duplicates to show they get rejected, checks membership, removes one code, and prints the updated size.
3. Task 3: Concurrent Map (ConcurrentHashMap): Maps 55 student IDs to courses, looks up a student's course, updates it with replace(), checks keys with containsKey(), removes one entry, and lists all remaining registrations.
4. Task 4: Concurrent Queue (ConcurrentLinkedQueue): Queues 8 registration requests with offer(), checks the first one with peek(), and processes them in FIFO order with poll() until the queue is empty.
5. Task 5: Parallel Stream Analysis: Uses parallelStream(), forEach(), filter(), and count() on the Task 3 data to print which threads are working, count students per course, and find the most popular course.
