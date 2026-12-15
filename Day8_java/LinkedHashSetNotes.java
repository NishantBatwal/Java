import java.util.*;

/**
 * LINKEDHASHSET IN JAVA - COMPLETE CLASSROOM NOTES
 *
 * Save this file as: LinkedHashSetNotes.java
 *
 * Compile: javac LinkedHashSetNotes.java
 * Run:     java LinkedHashSetNotes
 *
 * LinkedHashSet is a class in java.util that implements the Set interface.
 * It stores unique elements and maintains their insertion order.
 *
 * IMPORTANT:
 * - Duplicate elements are not stored.
 * - Iteration follows insertion order.
 * - It permits one null element.
 * - It is not synchronized (not thread-safe by default).
 * - Basic add, remove and contains operations are generally O(1) on average,
 *   assuming good hash distribution.
 */
public class LinkedHashSetNotes {

    public static void main(String[] args) {
        definitionAndProperties();
        createAndAddElements();
        duplicateElements();
        searchingAndSize();
        removeOperations();
        iterationExamples();
        bulkOperations();
        nullExample();
        customObjectExample();
        compareSetImplementations();
        commonMistakes();
    }

    // ------------------------------------------------------------
    // 1. DEFINITION AND PROPERTIES
    // ------------------------------------------------------------

    static void definitionAndProperties() {
        System.out.println("\n========== 1. DEFINITION AND PROPERTIES ==========");

        System.out.println("LinkedHashSet is a Set implementation that stores unique elements");
        System.out.println("and maintains the order in which elements were inserted.");

        System.out.println("\nImportant properties:");
        System.out.println("1. Duplicate elements are not allowed.");
        System.out.println("2. Insertion order is maintained.");
        System.out.println("3. One null element is permitted.");
        System.out.println("4. It is not synchronized.");
        System.out.println("5. Basic add(), remove() and contains() are generally O(1) on average.");
        System.out.println("6. It combines hashing with a linked structure to maintain order.");
    }

    // ------------------------------------------------------------
    // 2. CREATING LINKEDHASHSET AND ADDING ELEMENTS
    // ------------------------------------------------------------

    static void createAndAddElements() {
        System.out.println("\n========== 2. CREATING LINKEDHASHSET AND ADDING ==========");

        // Creating an empty LinkedHashSet of Integer values.
        LinkedHashSet<Integer> numbers = new LinkedHashSet<>();

        // add(element): adds the element if it is not already present.
        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        // LinkedHashSet keeps the insertion order: 50, 10, 30, 20.
        System.out.println("Numbers: " + numbers);

        // Creating LinkedHashSet from an existing collection.
        List<String> names = Arrays.asList("Rahul", "Asha", "Meera", "Asha");
        LinkedHashSet<String> uniqueNames = new LinkedHashSet<>(names);

        // The second Asha is ignored; first insertion position is retained.
        System.out.println("Unique names in insertion order: " + uniqueNames);
    }

    // ------------------------------------------------------------
    // 3. DUPLICATE ELEMENTS
    // ------------------------------------------------------------

    static void duplicateElements() {
        System.out.println("\n========== 3. DUPLICATE ELEMENTS ==========");

        LinkedHashSet<String> courses = new LinkedHashSet<>();

        // add() returns true when a new element is inserted.
        System.out.println("Add Java: " + courses.add("Java"));
        System.out.println("Add Python: " + courses.add("Python"));

        // Duplicate: add() returns false and insertion order is unchanged.
        System.out.println("Add Java again: " + courses.add("Java"));

        courses.add("SQL");

        System.out.println("Final courses: " + courses);
        System.out.println("Size: " + courses.size());
    }

    // ------------------------------------------------------------
    // 4. SEARCHING AND SIZE METHODS
    // ------------------------------------------------------------

    static void searchingAndSize() {
        System.out.println("\n========== 4. SEARCHING AND SIZE METHODS ==========");

        LinkedHashSet<Integer> numbers = new LinkedHashSet<>(
                Arrays.asList(10, 20, 30, 40)
        );

        // contains(element): checks whether an element exists.
        System.out.println("Contains 20? " + numbers.contains(20));
        System.out.println("Contains 99? " + numbers.contains(99));

        // size(): returns the number of unique elements.
        System.out.println("Size: " + numbers.size());

        // isEmpty(): checks whether the set has no elements.
        System.out.println("Is empty? " + numbers.isEmpty());

        // LinkedHashSet is not index-based; there is no get(index) method.
    }

    // ------------------------------------------------------------
    // 5. REMOVE OPERATIONS
    // ------------------------------------------------------------

    static void removeOperations() {
        System.out.println("\n========== 5. REMOVE OPERATIONS ==========");

        LinkedHashSet<String> subjects = new LinkedHashSet<>(
                Arrays.asList("Java", "Python", "SQL", "HTML", "CSS")
        );

        System.out.println("Original: " + subjects);

        // remove(element): removes the specified element.
        subjects.remove("SQL");
        System.out.println("After removing SQL: " + subjects);

        // remove() returns false if the element was not present.
        boolean removed = subjects.remove("C++");
        System.out.println("Was C++ removed? " + removed);

        // clear(): removes all elements.
        subjects.clear();
        System.out.println("After clear(): " + subjects);
    }

    // ------------------------------------------------------------
    // 6. ITERATION - INSERTION ORDER
    // ------------------------------------------------------------

    static void iterationExamples() {
        System.out.println("\n========== 6. ITERATION ==========");

        LinkedHashSet<String> languages = new LinkedHashSet<>();

        languages.add("Java");
        languages.add("Python");
        languages.add("C");
        languages.add("JavaScript");

        // Enhanced for loop follows insertion order.
        System.out.println("Using for-each:");
        for (String language : languages) {
            System.out.println(language);
        }

        // Iterator also follows insertion order.
        System.out.println("Using Iterator:");
        Iterator<String> iterator = languages.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // LinkedHashSet does not provide descendingIterator().
        // It preserves insertion order, not sorted order.
    }

    // ------------------------------------------------------------
    // 7. BULK OPERATIONS
    // ------------------------------------------------------------

    static void bulkOperations() {
        System.out.println("\n========== 7. BULK OPERATIONS ==========");

        LinkedHashSet<Integer> setA = new LinkedHashSet<>(
                Arrays.asList(10, 20, 30, 40)
        );

        LinkedHashSet<Integer> setB = new LinkedHashSet<>(
                Arrays.asList(30, 40, 50, 60)
        );

        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);

        // addAll(): union - adds all unique elements from another collection.
        LinkedHashSet<Integer> union = new LinkedHashSet<>(setA);
        union.addAll(setB);
        System.out.println("Union: " + union);

        // retainAll(): intersection - keeps only common elements.
        LinkedHashSet<Integer> intersection = new LinkedHashSet<>(setA);
        intersection.retainAll(setB);
        System.out.println("Intersection: " + intersection);

        // removeAll(): difference - removes elements found in another collection.
        LinkedHashSet<Integer> difference = new LinkedHashSet<>(setA);
        difference.removeAll(setB);
        System.out.println("A - B: " + difference);

        // containsAll(): checks whether all elements of another collection exist.
        System.out.println("A contains all of B? " + setA.containsAll(setB));
    }

    // ------------------------------------------------------------
    // 8. NULL ELEMENT
    // ------------------------------------------------------------

    static void nullExample() {
        System.out.println("\n========== 8. NULL ELEMENT ==========");

        LinkedHashSet<String> values = new LinkedHashSet<>();

        // LinkedHashSet allows one null element.
        values.add(null);
        values.add("Java");
        values.add(null); // Second null is a duplicate.

        System.out.println("Values: " + values);
        System.out.println("Contains null? " + values.contains(null));

        values.remove(null);
        System.out.println("After removing null: " + values);
    }

    // ------------------------------------------------------------
    // 9. LINKEDHASHSET WITH CUSTOM OBJECTS
    // ------------------------------------------------------------

    static void customObjectExample() {
        System.out.println("\n========== 9. LINKEDHASHSET WITH CUSTOM OBJECTS ==========");

        LinkedHashSet<Student> students = new LinkedHashSet<>();

        students.add(new Student(101, "Asha"));
        students.add(new Student(102, "Rahul"));
        students.add(new Student(103, "Meera"));

        // These are different Student objects. Without equals() and hashCode()
        // based on student identity (for example, ID), both may be stored.
        students.add(new Student(101, "Asha"));

        System.out.println("Students:");
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("\nNumber of Student objects: " + students.size());
        System.out.println("Notice: to prevent logically duplicate Student records,");
        System.out.println("implement equals() and hashCode() using a stable unique field.");
    }

    static class Student {
        int id;
        String name;

        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        @Override
        public String toString() {
            return "Student{id=" + id + ", name='" + name + "'}";
        }
    }

    // ------------------------------------------------------------
    // 10. HASHSET VS LINKEDHASHSET VS TREESET
    // ------------------------------------------------------------

    static void compareSetImplementations() {
        System.out.println("\n========== 10. COMPARISON OF SET IMPLEMENTATIONS ==========");

        System.out.println("HashSet:");
        System.out.println("- Stores unique elements.");
        System.out.println("- Does not guarantee iteration order.");
        System.out.println("- Basic operations are generally O(1) on average.");

        System.out.println("\nLinkedHashSet:");
        System.out.println("- Stores unique elements.");
        System.out.println("- Maintains insertion order.");
        System.out.println("- Basic operations are generally O(1) on average.");

        System.out.println("\nTreeSet:");
        System.out.println("- Stores unique elements.");
        System.out.println("- Maintains sorted order.");
        System.out.println("- Basic operations are generally O(log n).");
    }

    // ------------------------------------------------------------
    // 11. COMMON MISTAKES AND IMPORTANT NOTES
    // ------------------------------------------------------------

    static void commonMistakes() {
        System.out.println("\n========== 11. COMMON MISTAKES ==========");

        System.out.println("1. LinkedHashSet does not provide get(index) or set(index, value).");
        System.out.println("2. Duplicate elements are ignored.");
        System.out.println("3. Insertion order is maintained; values are not automatically sorted.");
        System.out.println("4. One null element is allowed.");
        System.out.println("5. LinkedHashSet is not synchronized.");
        System.out.println("6. For custom objects, equals() and hashCode() determine duplicates.");
        System.out.println("7. Do not modify fields used by equals() or hashCode() while an");
        System.out.println("   object is stored in the set.");
        System.out.println("8. Use Collections.synchronizedSet(...) or a concurrent collection");
        System.out.println("   when multiple threads need safe shared access.");

        System.out.println("\nIMPORTANT DEFINITIONS:");
        System.out.println("Set: A collection that does not allow duplicate elements.");
        System.out.println("Insertion order: The order in which elements were added.");
        System.out.println("Hashing: A technique used to locate elements efficiently.");
        System.out.println("equals(): Checks logical equality between objects.");
        System.out.println("hashCode(): Supplies a hash value used by hash-based collections.");
    }
}
