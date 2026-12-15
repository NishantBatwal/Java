import java.util.*;

/**
 * TREESET IN JAVA - COMPLETE CLASSROOM NOTES
 *
 * Save this file as: TreeSetNotes.java
 *
 * Compile: javac TreeSetNotes.java
 * Run:     java TreeSetNotes
 *
 * TreeSet is a class in java.util that implements the Set interface.
 * It stores unique elements in sorted order.
 *
 * IMPORTANT:
 * - Duplicate elements are not stored.
 * - Elements are sorted according to natural ordering by default.
 * - A Comparator can define a custom sorting order.
 * - TreeSet does not allow null when using natural ordering.
 * - TreeSet is not synchronized.
 * - Common operations such as add, remove and contains take O(log n) time.
 */
public class TreeSetNotes {

    public static void main(String[] args) {

        definitionAndProperties();
        basicCreationAndAdd();
        retrievingAndSearching();
        removeOperations();
        navigationMethods();
        firstLastAndPollMethods();
        comparatorExamples();
        bulkOperations();
        iterationExamples();
        customObjectExample();
        treeSetVsOtherSets();
        commonMistakes();
    }

    // ------------------------------------------------------------
    // 1. DEFINITION AND PROPERTIES
    // ------------------------------------------------------------

    static void definitionAndProperties() {
        System.out.println("\n========== 1. DEFINITION AND PROPERTIES ==========");

        System.out.println("TreeSet is a Java collection that stores unique elements");
        System.out.println("in sorted order. It implements the Set interface.");

        System.out.println("\nImportant properties:");
        System.out.println("1. Duplicate elements are not allowed.");
        System.out.println("2. Elements are automatically sorted.");
        System.out.println("3. Natural ordering is used by default.");
        System.out.println("4. Comparator can provide custom ordering.");
        System.out.println("5. Null is not supported with natural ordering.");
        System.out.println("6. TreeSet is not synchronized.");
        System.out.println("7. add(), remove() and contains() generally take O(log n).");
    }

    // ------------------------------------------------------------
    // 2. CREATING A TREESET AND ADDING ELEMENTS
    // ------------------------------------------------------------

    static void basicCreationAndAdd() {
        System.out.println("\n========== 2. CREATING TREESET AND ADDING ELEMENTS ==========");

        // Creating an empty TreeSet of Integer values.
        TreeSet<Integer> numbers = new TreeSet<>();

        // add(element): adds an element if it is not already present.
        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);
        numbers.add(10); // Duplicate: ignored.

        // TreeSet automatically sorts numbers in ascending order.
        System.out.println("Numbers: " + numbers);
        // Expected: [10, 20, 30, 50]

        // add() returns true if the element was added.
        boolean added = numbers.add(40);
        System.out.println("Was 40 added? " + added);

        boolean duplicateAdded = numbers.add(20);
        System.out.println("Was duplicate 20 added? " + duplicateAdded);

        System.out.println("Final numbers: " + numbers);

        // Creating TreeSet using a collection.
        List<String> names = Arrays.asList("Ravi", "Asha", "Meera", "Asha");
        TreeSet<String> sortedNames = new TreeSet<>(names);
        System.out.println("Sorted unique names: " + sortedNames);
    }

    // ------------------------------------------------------------
    // 3. RETRIEVING AND SEARCHING
    // ------------------------------------------------------------

    static void retrievingAndSearching() {
        System.out.println("\n========== 3. SEARCHING METHODS ==========");

        TreeSet<Integer> numbers = new TreeSet<>(
                Arrays.asList(10, 20, 30, 40, 50, 60)
        );

        // contains(element): checks whether an element exists.
        System.out.println("Contains 30? " + numbers.contains(30));
        System.out.println("Contains 99? " + numbers.contains(99));

        // size(): returns number of unique elements.
        System.out.println("Size: " + numbers.size());

        // isEmpty(): checks whether the set has no elements.
        System.out.println("Is empty? " + numbers.isEmpty());

        // TreeSet has no get(index) method because it is not index-based.
        // Use first(), last(), or navigation methods instead.
    }

    // ------------------------------------------------------------
    // 4. REMOVING ELEMENTS
    // ------------------------------------------------------------

    static void removeOperations() {
        System.out.println("\n========== 4. REMOVE OPERATIONS ==========");

        TreeSet<String> subjects = new TreeSet<>(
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
        TreeSet<Integer> values = new TreeSet<>(Arrays.asList(1, 2, 3));
        values.clear();
        System.out.println("After clear(): " + values);
    }

    // ------------------------------------------------------------
    // 5. NAVIGATION METHODS
    // ------------------------------------------------------------

    static void navigationMethods() {
        System.out.println("\n========== 5. NAVIGATION METHODS ==========");

        TreeSet<Integer> numbers = new TreeSet<>(
                Arrays.asList(10, 20, 30, 40, 50)
        );

        System.out.println("Set: " + numbers);

        // lower(value): greatest element strictly less than value.
        System.out.println("lower(30): " + numbers.lower(30)); // 20

        // floor(value): greatest element less than or equal to value.
        System.out.println("floor(30): " + numbers.floor(30)); // 30

        // higher(value): smallest element strictly greater than value.
        System.out.println("higher(30): " + numbers.higher(30)); // 40

        // ceiling(value): smallest element greater than or equal to value.
        System.out.println("ceiling(30): " + numbers.ceiling(30)); // 30

        System.out.println("lower(10): " + numbers.lower(10)); // null
        System.out.println("higher(50): " + numbers.higher(50)); // null
    }

    // ------------------------------------------------------------
    // 6. FIRST, LAST, POLL FIRST AND POLL LAST
    // ------------------------------------------------------------

    static void firstLastAndPollMethods() {
        System.out.println("\n========== 6. FIRST, LAST AND POLL METHODS ==========");

        TreeSet<Integer> numbers = new TreeSet<>(
                Arrays.asList(40, 10, 30, 20, 50)
        );

        // first(): returns the smallest element.
        System.out.println("First: " + numbers.first());

        // last(): returns the largest element.
        System.out.println("Last: " + numbers.last());

        // pollFirst(): retrieves and removes the smallest element.
        System.out.println("pollFirst(): " + numbers.pollFirst());
        System.out.println("After pollFirst(): " + numbers);

        // pollLast(): retrieves and removes the largest element.
        System.out.println("pollLast(): " + numbers.pollLast());
        System.out.println("After pollLast(): " + numbers);
    }

    // ------------------------------------------------------------
    // 7. COMPARATOR - CUSTOM SORTING
    // ------------------------------------------------------------

    static void comparatorExamples() {
        System.out.println("\n========== 7. COMPARATOR AND CUSTOM SORTING ==========");

        // Default TreeSet order is ascending.
        TreeSet<Integer> ascending = new TreeSet<>();
        ascending.addAll(Arrays.asList(50, 10, 40, 20, 30));
        System.out.println("Ascending: " + ascending);

        // Comparator.reverseOrder() sorts in descending order.
        TreeSet<Integer> descending = new TreeSet<>(Comparator.reverseOrder());
        descending.addAll(Arrays.asList(50, 10, 40, 20, 30));
        System.out.println("Descending: " + descending);

        // Custom comparator: sort strings by length, then alphabetically.
        TreeSet<String> byLength = new TreeSet<>(
                Comparator.comparingInt(String::length)
                          .thenComparing(Comparator.naturalOrder())
        );

        byLength.add("Java");
        byLength.add("SQL");
        byLength.add("Python");
        byLength.add("C");
        byLength.add("HTML");

        System.out.println("Sorted by length, then name: " + byLength);

        // IMPORTANT:
        // TreeSet uses compareTo() or Comparator.compare() to determine
        // whether two values occupy the same sorted position.
        // If comparison returns 0, TreeSet treats them as duplicates.
    }

    // ------------------------------------------------------------
    // 8. BULK OPERATIONS
    // ------------------------------------------------------------

    static void bulkOperations() {
        System.out.println("\n========== 8. BULK OPERATIONS ==========");

        TreeSet<Integer> setA = new TreeSet<>(Arrays.asList(10, 20, 30, 40));
        TreeSet<Integer> setB = new TreeSet<>(Arrays.asList(30, 40, 50, 60));

        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);

        // addAll(): union - adds all unique elements from another collection.
        TreeSet<Integer> union = new TreeSet<>(setA);
        union.addAll(setB);
        System.out.println("Union: " + union);

        // retainAll(): intersection - keeps only common elements.
        TreeSet<Integer> intersection = new TreeSet<>(setA);
        intersection.retainAll(setB);
        System.out.println("Intersection: " + intersection);

        // removeAll(): difference - removes elements found in another collection.
        TreeSet<Integer> difference = new TreeSet<>(setA);
        difference.removeAll(setB);
        System.out.println("A - B: " + difference);

        // containsAll(): checks whether all elements of another collection exist.
        System.out.println("A contains all of B? " + setA.containsAll(setB));
    }

    // ------------------------------------------------------------
    // 9. ITERATING THROUGH TREESET
    // ------------------------------------------------------------

    static void iterationExamples() {
        System.out.println("\n========== 9. ITERATION ==========");

        TreeSet<String> languages = new TreeSet<>(
                Arrays.asList("Java", "Python", "C", "JavaScript")
        );

        // Enhanced for loop: ascending order.
        System.out.println("Ascending using for-each:");
        for (String language : languages) {
            System.out.println(language);
        }

        // Iterator: also follows the set's ascending order.
        System.out.println("Using Iterator:");
        Iterator<String> iterator = languages.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // descendingIterator(): iterates in descending order.
        System.out.println("Using descendingIterator():");
        Iterator<String> descendingIterator = languages.descendingIterator();
        while (descendingIterator.hasNext()) {
            System.out.println(descendingIterator.next());
        }

        // descendingSet(): provides a reverse-order view of this set.
        System.out.println("Descending view: " + languages.descendingSet());
    }

    // ------------------------------------------------------------
    // 10. TREESET WITH CUSTOM OBJECTS
    // ------------------------------------------------------------

    static void customObjectExample() {
        System.out.println("\n========== 10. TREESET WITH CUSTOM OBJECTS ==========");

        // For custom objects, TreeSet needs a way to compare objects.
        // Here we provide a Comparator based on student ID.
        TreeSet<Student> students = new TreeSet<>(
                Comparator.comparingInt(student -> student.id)
        );

        students.add(new Student(103, "Meera"));
        students.add(new Student(101, "Asha"));
        students.add(new Student(102, "Rahul"));

        for (Student student : students) {
            System.out.println(student);
        }

        // If two students have the same ID, comparator returns 0.
        // TreeSet will treat the second one as a duplicate.
        boolean added = students.add(new Student(101, "Another Asha"));
        System.out.println("Added another student with ID 101? " + added);
        System.out.println("Students: " + students);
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
    // 11. TREESET VS HASHSET VS LINKEDHASHSET
    // ------------------------------------------------------------

    static void treeSetVsOtherSets() {
        System.out.println("\n========== 11. TREESET VS OTHER SETS ==========");

        System.out.println("HashSet:");
        System.out.println("- Unique elements.");
        System.out.println("- No guaranteed iteration order.");
        System.out.println("- Usually faster average add/remove/contains.");

        System.out.println("\nLinkedHashSet:");
        System.out.println("- Unique elements.");
        System.out.println("- Maintains insertion order.");

        System.out.println("\nTreeSet:");
        System.out.println("- Unique elements.");
        System.out.println("- Maintains sorted order.");
        System.out.println("- Common operations take O(log n).");
        System.out.println("- Supports navigation methods such as lower(), floor(), higher().");
    }

    // ------------------------------------------------------------
    // 12. COMMON MISTAKES AND IMPORTANT NOTES
    // ------------------------------------------------------------

    static void commonMistakes() {
        System.out.println("\n========== 12. COMMON MISTAKES ==========");

        System.out.println("1. TreeSet does not have get(index) or set(index, value).");
        System.out.println("2. Duplicate values are ignored.");
        System.out.println("3. Natural ordering requires mutually comparable elements.");
        System.out.println("4. Null is not accepted with natural ordering.");
        System.out.println("5. Custom objects need Comparable or a Comparator.");
        System.out.println("6. If compare() or compareTo() returns 0, TreeSet treats");
        System.out.println("   those elements as equivalent for set uniqueness.");
        System.out.println("7. TreeSet is not thread-safe; synchronize externally if needed.");
        System.out.println("8. Do not modify fields used for sorting while an object is in the set.");
        System.out.println("9. Use first(), last(), lower(), floor(), higher(), ceiling()");
        System.out.println("   instead of trying to access elements by index.");

        System.out.println("\nDEFINITIONS TO REMEMBER:");
        System.out.println("Comparable: Defines natural ordering inside the class using compareTo().");
        System.out.println("Comparator: Defines an external/custom ordering using compare().");
        System.out.println("SortedSet: A Set that maintains elements in sorted order.");
        System.out.println("NavigableSet: A SortedSet that adds navigation methods.");
        System.out.println("TreeSet implements NavigableSet.");
    }
}
