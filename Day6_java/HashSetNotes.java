import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 * HASHSET COMPLETE NOTES
 *
 * HashSet is a collection class in java.util that implements the Set
 * interface. It stores unique elements and does not allow duplicates.
 *
 * Important characteristics:
 * - Duplicate elements are not allowed.
 * - It does not guarantee insertion order.
 * - It allows one null element.
 * - It uses hashing internally to store and find elements.
 * - It is not synchronized by default.
 *
 * Note:
 * HashSet is useful when you need to store unique values and do not
 * need elements to remain in insertion order.
 */
public class HashSetNotes {

    public static void main(String[] args) {

        // ------------------------------------------------------------
        // 1. CREATING A HASHSET
        // ------------------------------------------------------------

        // Creates an empty HashSet that stores String values.
        HashSet<String> fruits = new HashSet<>();

        // Creates a HashSet from an existing collection.
        HashSet<String> colors =
                new HashSet<>(Arrays.asList("Red", "Green", "Blue"));

        // HashSet can also store numbers using wrapper classes.
        HashSet<Integer> numbers = new HashSet<>();

        // ------------------------------------------------------------
        // 2. add(element)
        // ------------------------------------------------------------

        // DEFINITION:
        // Adds an element to the HashSet.
        // Returns true if the element was added.
        // If the element already exists, it is not added and false is returned.
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        System.out.println("After add(): " + fruits);

        // Adding a duplicate value.
        boolean addedAgain = fruits.add("Apple");
        System.out.println("Was duplicate Apple added? " + addedAgain);
        System.out.println("HashSet after duplicate add: " + fruits);

        // ------------------------------------------------------------
        // 3. addAll(collection)
        // ------------------------------------------------------------

        // DEFINITION:
        // Adds all elements from another collection to this HashSet.
        // Duplicate values are automatically ignored.
        HashSet<String> moreFruits =
                new HashSet<>(Arrays.asList("Orange", "Grapes", "Apple"));
        fruits.addAll(moreFruits);
        System.out.println("After addAll(): " + fruits);

        // ------------------------------------------------------------
        // 4. contains(element)
        // ------------------------------------------------------------

        // DEFINITION:
        // Checks whether the specified element exists in the HashSet.
        // Returns true if found; otherwise false.
        System.out.println("Contains Mango? " + fruits.contains("Mango"));
        System.out.println("Contains Kiwi? " + fruits.contains("Kiwi"));

        // ------------------------------------------------------------
        // 5. remove(element)
        // ------------------------------------------------------------

        // DEFINITION:
        // Removes the specified element from the HashSet.
        // Returns true if the element was present and removed;
        // otherwise returns false.
        boolean removed = fruits.remove("Banana");
        System.out.println("Was Banana removed? " + removed);
        System.out.println("After remove(): " + fruits);

        // ------------------------------------------------------------
        // 6. size()
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns the total number of unique elements in the HashSet.
        System.out.println("Number of fruits: " + fruits.size());

        // ------------------------------------------------------------
        // 7. isEmpty()
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns true if the HashSet contains no elements.
        // Otherwise, returns false.
        System.out.println("Is fruits HashSet empty? " + fruits.isEmpty());

        // ------------------------------------------------------------
        // 8. clear()
        // ------------------------------------------------------------

        // DEFINITION:
        // Removes all elements from the HashSet.
        // After clear(), size() becomes 0.
        HashSet<String> temporarySet =
                new HashSet<>(Arrays.asList("One", "Two", "Three"));
        temporarySet.clear();
        System.out.println("After clear(): " + temporarySet);
        System.out.println("Is temporarySet empty? " + temporarySet.isEmpty());

        // ------------------------------------------------------------
        // 9. Iterating through a HashSet
        // ------------------------------------------------------------

        // DEFINITION:
        // A for-each loop can visit every element in a HashSet.
        // The order is not guaranteed, so do not rely on a specific order.
        System.out.println("Printing fruits using for-each:");
        for (String fruit : fruits) {
            System.out.println(fruit);
        }

        // ------------------------------------------------------------
        // 10. Using an Iterator
        // ------------------------------------------------------------

        // DEFINITION:
        // iterator() returns an Iterator that can traverse the Set.
        // hasNext() checks whether another element is available.
        // next() returns the next element.
        System.out.println("Printing using Iterator:");
        java.util.Iterator<String> iterator = fruits.iterator();

        while (iterator.hasNext()) {
            String fruit = iterator.next();
            System.out.println(fruit);
        }

        // ------------------------------------------------------------
        // 11. removeAll(collection)
        // ------------------------------------------------------------

        // DEFINITION:
        // Removes from this HashSet all elements that are also present
        // in the supplied collection.
        HashSet<Integer> marks =
                new HashSet<>(Arrays.asList(10, 20, 30, 40, 50));
        marks.removeAll(Arrays.asList(20, 40));
        System.out.println("After removeAll(): " + marks);

        // ------------------------------------------------------------
        // 12. retainAll(collection)
        // ------------------------------------------------------------

        // DEFINITION:
        // Keeps only elements that are also present in the supplied
        // collection. All other elements are removed.
        HashSet<Integer> scores =
                new HashSet<>(Arrays.asList(10, 20, 30, 40, 50));
        scores.retainAll(Arrays.asList(20, 40, 60));
        System.out.println("After retainAll(): " + scores);

        // ------------------------------------------------------------
        // 13. containsAll(collection)
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns true if this HashSet contains every element
        // in the supplied collection; otherwise false.
        HashSet<String> requiredSkills =
                new HashSet<>(Arrays.asList("Java", "SQL", "HTML"));
        System.out.println("Contains Java and SQL? "
                + requiredSkills.containsAll(Arrays.asList("Java", "SQL")));

        // ------------------------------------------------------------
        // 14. clone()
        // ------------------------------------------------------------

        // DEFINITION:
        // Creates and returns a shallow copy of this HashSet.
        // The elements themselves are not cloned.
        @SuppressWarnings("unchecked")
        HashSet<String> copiedFruits = (HashSet<String>) fruits.clone();
        System.out.println("Copied HashSet: " + copiedFruits);

        // ------------------------------------------------------------
        // 15. toArray()
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns an array containing all elements in the HashSet.
        // The typed form below returns a String[].
        String[] fruitArray = fruits.toArray(new String[0]);
        System.out.println("Elements in array:");
        for (String fruit : fruitArray) {
            System.out.println(fruit);
        }

        // ------------------------------------------------------------
        // 16. HashSet allows one null element
        // ------------------------------------------------------------

        // DEFINITION:
        // HashSet permits one null value. Additional null insertions
        // do not create additional entries.
        HashSet<String> nullableSet = new HashSet<>();
        nullableSet.add(null);
        nullableSet.add(null);
        nullableSet.add("Java");
        System.out.println("HashSet with null: " + nullableSet);
        System.out.println("Number of elements: " + nullableSet.size());

        // ------------------------------------------------------------
        // 17. Set operations: UNION
        // ------------------------------------------------------------

        // DEFINITION:
        // Union contains all unique elements from both sets.
        // addAll() can be used to perform union.
        HashSet<Integer> setA =
                new HashSet<>(Arrays.asList(1, 2, 3, 4));
        HashSet<Integer> setB =
                new HashSet<>(Arrays.asList(3, 4, 5, 6));

        HashSet<Integer> union = new HashSet<>(setA);
        union.addAll(setB);
        System.out.println("Union: " + union);

        // ------------------------------------------------------------
        // 18. Set operations: INTERSECTION
        // ------------------------------------------------------------

        // DEFINITION:
        // Intersection contains only elements common to both sets.
        // retainAll() can be used to perform intersection.
        HashSet<Integer> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);
        System.out.println("Intersection: " + intersection);

        // ------------------------------------------------------------
        // 19. Set operations: DIFFERENCE
        // ------------------------------------------------------------

        // DEFINITION:
        // Difference (A - B) contains elements present in A
        // but not present in B. removeAll() performs this operation.
        HashSet<Integer> difference = new HashSet<>(setA);
        difference.removeAll(setB);
        System.out.println("Difference (A - B): " + difference);

        // ------------------------------------------------------------
        // 20. equals()
        // ------------------------------------------------------------

        // DEFINITION:
        // Checks whether two sets contain exactly the same elements.
        // Set equality does not depend on the order of elements.
        HashSet<Integer> setC =
                new HashSet<>(Arrays.asList(1, 2, 3));
        HashSet<Integer> setD =
                new HashSet<>(Arrays.asList(3, 2, 1));
        System.out.println("Are setC and setD equal? " + setC.equals(setD));

        // ------------------------------------------------------------
        // 21. Converting other Set implementations
        // ------------------------------------------------------------

        // HashSet: does not guarantee iteration order.
        // LinkedHashSet: maintains insertion order.
        // TreeSet: stores elements in sorted order.
        Set<String> linkedSet = new LinkedHashSet<>();
        linkedSet.add("C");
        linkedSet.add("A");
        linkedSet.add("B");
        System.out.println("LinkedHashSet: " + linkedSet);

        Set<String> treeSet = new TreeSet<>();
        treeSet.add("C");
        treeSet.add("A");
        treeSet.add("B");
        System.out.println("TreeSet: " + treeSet);

        // ------------------------------------------------------------
        // 22. IMPORTANT: HASHSET DOES NOT HAVE INDEX METHODS
        // ------------------------------------------------------------

        // HashSet does not support get(index), set(index, value),
        // or remove(index), because it is not an index-based collection.
        // To access elements, iterate through the set.
        //
        // Example of an invalid operation (do not uncomment):
        // fruits.get(0);

        // ------------------------------------------------------------
        // 23. IMPORTANT: OBJECTS AND hashCode()/equals()
        // ------------------------------------------------------------

        // HashSet uses hashCode() and equals() to identify duplicates.
        // For custom classes, override equals() and hashCode() consistently
        // when objects should be considered equal based on their data.
        //
        // Example:
        // If two Student objects have the same roll number and roll number
        // defines identity, implement equals() and hashCode() using rollNo.
        // Otherwise, two different Student objects may both be stored.

        System.out.println("Colors: " + colors);
    }
}

/*
QUICK REVISION TABLE

add(element)             : Adds an element if it is not already present.
addAll(collection)       : Adds all unique elements from another collection.
contains(element)        : Checks whether an element exists.
remove(element)          : Removes the specified element.
size()                   : Returns the number of unique elements.
isEmpty()                : Checks whether the set has no elements.
clear()                  : Removes all elements.
iterator()               : Returns an iterator to traverse the set.
removeAll(collection)    : Removes elements also found in another collection.
retainAll(collection)    : Keeps only common elements.
containsAll(collection) : Checks whether all supplied elements are present.
clone()                  : Creates a shallow copy.
toArray()                : Converts set elements into an array.
equals(otherSet)         : Checks whether two sets contain the same elements.

SET OPERATIONS

Union        : All unique elements from both sets (addAll).
Intersection: Only common elements (retainAll).
Difference  : Elements in first set but not second (removeAll).

HASHSET vs OTHER SET TYPES

HashSet       : No guaranteed iteration order.
LinkedHashSet : Maintains insertion order.
TreeSet       : Stores elements in sorted order.

IMPORTANT DIFFERENCES FROM ARRAYLIST

1. HashSet does not allow duplicate elements; ArrayList does.
2. HashSet has no index-based get() or set() methods.
3. HashSet does not guarantee insertion order.
4. ArrayList preserves insertion order and supports indexes.
5. Both can grow dynamically.

Compile:
    javac HashSetNotes.java

Run:
    java HashSetNotes
*/
