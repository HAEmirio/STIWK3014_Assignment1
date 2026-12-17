import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * STIWK3014 Real-Time Programming - Individual Assignment
 * Title: University Course Registration System using Concurrent Collections and Parallel Streams
 *
 * Demonstrates:
 *   Task 1: CopyOnWriteArrayList (add, size, contains, get)
 *   Task 2: ConcurrentHashMap.newKeySet() (add, contains, remove, size)
 *   Task 3: ConcurrentHashMap (put, get, replace, containsKey, remove)
 *   Task 4: ConcurrentLinkedQueue (offer, peek, poll, isEmpty)
 *   Task 5: Parallel Streams (parallelStream, forEach, filter, count)
 */
public class UniversityCourseRegistration {

    public static void main(String[] args) {
        System.out.println("=================================================================");
        System.out.println("  UNIVERSITY COURSE REGISTRATION SYSTEM (CONCURRENT EDITION)");
        System.out.println("=================================================================\n");

        // Shared course catalog used across tasks
        List<String> catalog = Arrays.asList(
                "STIWK3014", // Real-Time Programming
                "STIA1123",  // Programming II
                "STID3014",  // Database Systems
                "STIK2044",  // Operating Systems
                "STIN1013",  // Introduction to Artificial Intelligence
                "STIW2044",  // Mobile Programming
                "STIJ3054",  // Network Security
                "STQM1203"   // Discrete Structures
        );

        // =================================================================
        // TASK 1: Concurrent List (CopyOnWriteArrayList)
        // =================================================================
        System.out.println("--- TASK 1: Concurrent List (CopyOnWriteArrayList) ---");
        CopyOnWriteArrayList<String> registrationList = new CopyOnWriteArrayList<>();

        // Add 55 course registration records (duplicates naturally occur when students pick the same course)
        for (int i = 0; i < 55; i++) {
            String course = (i % 5 == 0) ? "STIWK3014" : catalog.get(i % catalog.size());
            registrationList.add(course);
        }

        // Display all registration records
        System.out.println("All Registration Records:");
        for (int i = 0; i < registrationList.size(); i++) {
            System.out.printf("  [%02d] %s%n", i, registrationList.get(i));
        }

        // Display total number of registration requests
        System.out.println("Total registration requests: " + registrationList.size());

        // Check whether specific courses exist in the list
        String courseToCheck = "STIWK3014";
        String missingCourse = "STIX9999";
        System.out.println("Contains " + courseToCheck + "? " + registrationList.contains(courseToCheck));
        System.out.println("Contains " + missingCourse + "? " + registrationList.contains(missingCourse));

        // Retrieve and display the registration record at index position 10
        System.out.println("Registration record at index 10: " + registrationList.get(10));
        System.out.println();

        // =================================================================
        // TASK 2: Concurrent Set (ConcurrentHashMap.newKeySet())
        // =================================================================
        System.out.println("--- TASK 2: Concurrent Set (ConcurrentHashMap.newKeySet) ---");
        Set<String> courseCodeSet = ConcurrentHashMap.newKeySet();

        // Add course codes into the Set
        for (String code : catalog) {
            boolean added = courseCodeSet.add(code);
            System.out.println("Adding " + code + " -> added: " + added);
        }

        // Attempt to add duplicate course codes
        String[] duplicates = {"STIWK3014", "STIA1123", "STID3014"};
        System.out.println("\nAttempting to add duplicate course codes:");
        for (String dup : duplicates) {
            boolean added = courseCodeSet.add(dup);
            System.out.println("Adding duplicate " + dup + " -> added: " + added);
        }

        // Display all unique course codes
        System.out.println("\nUnique course codes (" + courseCodeSet.size() + " total): " + courseCodeSet);

        // Check whether a course code exists
        String checkCode = "STIK2044";
        System.out.println("Does set contain " + checkCode + "? " + courseCodeSet.contains(checkCode));

        // Remove one course code
        String removeCode = "STQM1203";
        boolean removed = courseCodeSet.remove(removeCode);
        System.out.println("Removing " + removeCode + " -> removed: " + removed);
        System.out.println("Updated unique course codes (" + courseCodeSet.size() + " total): " + courseCodeSet);
        System.out.println();

        // =================================================================
        // TASK 3: Concurrent Map (ConcurrentHashMap)
        // =================================================================
        System.out.println("--- TASK 3: Concurrent Map (ConcurrentHashMap) ---");
        ConcurrentHashMap<String, String> studentRegistrations = new ConcurrentHashMap<>();

        // Add 55 student-course records
        for (int i = 1; i <= 55; i++) {
            String studentId = String.format("S%04d", 1000 + i);
            String course = (i % 5 == 0) ? "STIWK3014" : catalog.get(i % catalog.size());
            studentRegistrations.put(studentId, course);
        }

        System.out.println("Total student-course records inserted: " + studentRegistrations.size());

        // Retrieve the course registered by a specific student
        String targetStudent = "S1010";
        System.out.println("Course registered by " + targetStudent + ": " + studentRegistrations.get(targetStudent));

        // Update the course of a student
        String oldCourse = studentRegistrations.replace(targetStudent, "STIA1123");
        System.out.println("Updated " + targetStudent + " from " + oldCourse + " to " + studentRegistrations.get(targetStudent));

        // Check whether a student ID exists
        System.out.println("Contains student ID S1025? " + studentRegistrations.containsKey("S1025"));
        System.out.println("Contains student ID S9999? " + studentRegistrations.containsKey("S9999"));

        // Remove a student registration
        String studentToRemove = "S1055";
        String droppedCourse = studentRegistrations.remove(studentToRemove);
        System.out.println("Removed " + studentToRemove + " (was registered in " + droppedCourse + ")");

        // Display all registrations (sorted by Student ID for readable output)
        System.out.println("\nAll Current Registrations (" + studentRegistrations.size() + " total):");
        studentRegistrations.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.printf("  %s -> %s%n", entry.getKey(), entry.getValue()));
        System.out.println();

        // =================================================================
        // TASK 4: Concurrent Queue (ConcurrentLinkedQueue)
        // =================================================================
        System.out.println("--- TASK 4: Concurrent Queue (ConcurrentLinkedQueue) ---");
        ConcurrentLinkedQueue<String> requestQueue = new ConcurrentLinkedQueue<>();

        // Add registration requests into the queue
        String[] incomingRequests = {
                "REQ-01: S1001 ADD STIWK3014",
                "REQ-02: S1002 ADD STIA1123",
                "REQ-03: S1003 DROP STID3014",
                "REQ-04: S1004 UPDATE STIK2044 -> STIN1013",
                "REQ-05: S1005 ADD STIW2044",
                "REQ-06: S1006 ADD STIJ3054",
                "REQ-07: S1007 ADD STIWK3014",
                "REQ-08: S1008 DROP STQM1203"
        };
        for (String req : incomingRequests) {
            requestQueue.offer(req);
        }

        System.out.println("Queued " + requestQueue.size() + " registration requests.");

        // Display the first request waiting to be processed (without removing it)
        System.out.println("First request waiting (peek): " + requestQueue.peek());

        // Process and remove requests one by one until the queue is empty
        System.out.println("\nProcessing requests in FIFO order:");
        while (!requestQueue.isEmpty()) {
            String current = requestQueue.poll();
            System.out.println("  Processed: " + current + " | Remaining: " + requestQueue.size());
        }
        System.out.println("Queue empty? " + requestQueue.isEmpty());
        System.out.println();

        // =================================================================
        // TASK 5: Parallel Stream Analysis
        // =================================================================
        System.out.println("--- TASK 5: Parallel Stream Analysis ---");

        // Display thread names used during parallel processing of Task 3 registration data
        System.out.println("Sample thread names processing student registrations in parallel:");
        studentRegistrations.entrySet().parallelStream()
                .limit(16)
                .forEach(entry -> System.out.printf("  [%s] Processing %s -> %s%n",
                        Thread.currentThread().getName(), entry.getKey(), entry.getValue()));

        // Count the number of students registered for each course using parallelStream(), filter(), count()
        System.out.println("\nStudent Count per Course (using parallelStream, filter, count):");
        Map<String, Long> courseCounts = new ConcurrentHashMap<>();
        catalog.parallelStream().forEach(course -> {
            long count = studentRegistrations.values().parallelStream()
                    .filter(registeredCourse -> registeredCourse.equals(course))
                    .count();
            courseCounts.put(course, count);
            System.out.printf("  [%s] %s : %d students%n",
                    Thread.currentThread().getName(), course, count);
        });

        // Identify the most popular course
        Map.Entry<String, Long> mostPopular = courseCounts.entrySet().parallelStream()
                .max(Comparator.comparingLong(Map.Entry::getValue))
                .orElse(null);

        if (mostPopular != null) {
            System.out.printf("%nMost Popular Course: %s (%d students)%n",
                    mostPopular.getKey(), mostPopular.getValue());
        }

        System.out.println("\n=================================================================");
        System.out.println("  ALL TASKS COMPLETED SUCCESSFULLY");
        System.out.println("=================================================================");
    }
}