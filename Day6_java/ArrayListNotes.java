import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/**
 * ARRAYLIST COMPLETE NOTES
 *
 * ArrayList is a resizable array implementation of the List interface.
 * It stores elements in insertion order, allows duplicate values, and
 * provides index-based access.
 *
 * ArrayList belongs to java.util package.
 *
 * Important:
 * - Indexing starts from 0.
 * - Its size can grow or shrink dynamically.
 * - Use wrapper classes such as Integer instead of primitive int.
 * - ArrayList is not synchronized by default.
 */
public class ArrayListNotes {

    public static void main(String[] args) {

        // 1. CREATING AN ARRAYLIST
        // Creates an empty ArrayList that stores String values.
        ArrayList<String> fruits = new ArrayList<>();

        // Creates an ArrayList with initial values.
        ArrayList<String> colors =
                new ArrayList<>(Arrays.asList("Red", "Green", "Blue"));

        // ArrayList for numbers (use Integer, not int).
        ArrayList<Integer> numbers = new ArrayList<>();

        // 2. add(element)
        // DEFINITION: Adds an element at the end of the ArrayList.
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        System.out.println("After add(element): " + fruits);

        // 3. add(index, element)
        // DEFINITION: Inserts an element at the specified index.
        // Existing elements from that index shift one position right.
        fruits.add(1, "Orange");
        System.out.println("After add(index, element): " + fruits);

        // 4. get(index)
        // DEFINITION: Returns the element at the specified index.
        // This operation does not modify the ArrayList.
        System.out.println("Element at index 2: " + fruits.get(2));

        // 5. set(index, element)
        // DEFINITION: Replaces the element at the specified index.
        // Returns the old element. The ArrayList size does not change.
        String oldFruit = fruits.set(2, "Pineapple");
        System.out.println("Replaced element: " + oldFruit);
        System.out.println("After set(): " + fruits);

        // 6. remove(index)
        // DEFINITION: Removes the element at the specified index.
        // Later elements shift one position left. Returns removed element.
        String removedFruit = fruits.remove(1);
        System.out.println("Removed by index: " + removedFruit);
        System.out.println("After remove(index): " + fruits);

        // 7. remove(object)
        // DEFINITION: Removes the first occurrence of the given object.
        // Returns true if an element was removed; otherwise false.
        boolean wasRemoved = fruits.remove("Mango");
        System.out.println("Was Mango removed? " + wasRemoved);
        System.out.println("After remove(object): " + fruits);

        // IMPORTANT FOR INTEGER LISTS:
        // remove(1) means remove the element at index 1.
        // remove(Integer.valueOf(1)) means remove the value 1.
        numbers.add(10);
        numbers.add(20);
        numbers.add(1);
        numbers.remove(1); // Removes element at index 1 (20).
        numbers.remove(Integer.valueOf(1)); // Removes the value 1.
        System.out.println("Numbers after removals: " + numbers);

        // 8. size()
        // DEFINITION: Returns the number of elements currently in the list.
        System.out.println("Number of fruits: " + fruits.size());

        // 9. contains(object)
        // DEFINITION: Returns true if the specified element is present.
        System.out.println("Contains Apple? " + fruits.contains("Apple"));

        // 10. isEmpty()
        // DEFINITION: Returns true if the list has no elements.
        System.out.println("Is fruits list empty? " + fruits.isEmpty());

        // 11. indexOf(object)
        // DEFINITION: Returns the index of the first occurrence.
        // Returns -1 if the element is not found.
        ArrayList<String> names =
                new ArrayList<>(Arrays.asList("Asha", "Ravi", "Asha", "Neha"));
        System.out.println("First index of Asha: " + names.indexOf("Asha"));

        // 12. lastIndexOf(object)
        // DEFINITION: Returns the index of the last occurrence.
        // Returns -1 if the element is not found.
        System.out.println("Last index of Asha: " + names.lastIndexOf("Asha"));

        // 13. clear()
        // DEFINITION: Removes all elements from the ArrayList.
        // After clear(), size() becomes 0.
        ArrayList<String> temporaryList =
                new ArrayList<>(Arrays.asList("One", "Two", "Three"));
        temporaryList.clear();
        System.out.println("After clear(): " + temporaryList);

        // 14. addAll(collection)
        // DEFINITION: Adds all elements from another collection to this list.
        ArrayList<String> firstList =
                new ArrayList<>(Arrays.asList("Java", "Python"));
        ArrayList<String> secondList =
                new ArrayList<>(Arrays.asList("JavaScript", "C++"));
        firstList.addAll(secondList);
        System.out.println("After addAll(): " + firstList);

        // 15. addAll(index, collection)
        // DEFINITION: Inserts all elements from another collection
        // starting at the specified index.
        firstList.addAll(1, Arrays.asList("HTML", "CSS"));
        System.out.println("After addAll(index, collection): " + firstList);

        // 16. removeAll(collection)
        // DEFINITION: Removes every element that is also present
        // in the supplied collection.
        ArrayList<Integer> marks =
                new ArrayList<>(Arrays.asList(10, 20, 30, 20, 40));
        marks.removeAll(Arrays.asList(20, 40));
        System.out.println("After removeAll(): " + marks);

        // 17. retainAll(collection)
        // DEFINITION: Keeps only elements that are also present
        // in the supplied collection. Other elements are removed.
        ArrayList<Integer> scores =
                new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));
        scores.retainAll(Arrays.asList(20, 40, 60));
        System.out.println("After retainAll(): " + scores);

        // 18. toArray()
        // DEFINITION: Copies the list elements into an array.
        // This typed version returns a String array.
        ArrayList<String> subjects =
                new ArrayList<>(Arrays.asList("Java", "SQL", "HTML"));
        String[] subjectArray = subjects.toArray(new String[0]);
        System.out.println("Array elements:");
        for (String subject : subjectArray) {
            System.out.println(subject);
        }

        // 19. for-each loop
        // DEFINITION: Visits each element in the list, one by one.
        System.out.println("Printing using for-each:");
        for (String subject : subjects) {
            System.out.println(subject);
        }

        // 20. Traditional for loop
        // Useful when you need both the index and the element.
        System.out.println("Printing using a traditional for loop:");
        for (int i = 0; i < subjects.size(); i++) {
            System.out.println("Index " + i + ": " + subjects.get(i));
        }

        // 21. Collections.sort(list)
        // DEFINITION: Sorts the list in natural order.
        // Strings are sorted alphabetically; numbers in ascending order.
        ArrayList<Integer> values =
                new ArrayList<>(Arrays.asList(50, 10, 40, 20, 30));
        Collections.sort(values);
        System.out.println("Sorted ascending: " + values);

        // Collections.reverse(list) reverses the current order of elements.
        Collections.reverse(values);
        System.out.println("Reversed order: " + values);

        // 22. Difference between add() and set()
        ArrayList<String> demo =
                new ArrayList<>(Arrays.asList("A", "B", "C"));
        demo.add(1, "X"); // Inserts; size increases: [A, X, B, C]
        System.out.println("After insert: " + demo);
        demo.set(1, "Y"); // Replaces; size stays same: [A, Y, B, C]
        System.out.println("After replace: " + demo);

        // 23. INDEX BOUNDS
        // Valid get(), set(), and remove(index) indexes:
        // 0 to size() - 1.
        // For add(index, element), index can be 0 to size().
        // An invalid index causes IndexOutOfBoundsException.
        // Example (do not run): demo.get(100);

        // 24. WRAPPER CLASSES
        // ArrayList uses reference types, not primitive types.
        // Use Integer, Double, Character, Boolean, etc.
        ArrayList<Integer> integerList = new ArrayList<>();
        ArrayList<Double> decimalList = new ArrayList<>();
        ArrayList<Character> characterList = new ArrayList<>();

        integerList.add(100);     // int is automatically boxed to Integer.
        decimalList.add(95.5);    // double is automatically boxed to Double.
        characterList.add('A');   // char is automatically boxed to Character.

        System.out.println("Integer list: " + integerList);
        System.out.println("Decimal list: " + decimalList);
        System.out.println("Character list: " + characterList);

        // The colors list was created above to demonstrate initialization.
        System.out.println("Colors: " + colors);
    }
}

/*
QUICK REVISION TABLE

add(element)              : Adds an element at the end.
add(index, element)        : Inserts an element at a given index.
get(index)                : Returns the element at an index.
set(index, element)        : Replaces the element at an index.
remove(index)             : Removes the element at an index.
remove(object)             : Removes the first matching object.
size()                    : Returns the number of elements.
contains(object)          : Checks whether an element exists.
isEmpty()                 : Checks whether the list is empty.
indexOf(object)           : Returns the first matching index, or -1.
lastIndexOf(object)       : Returns the last matching index, or -1.
clear()                   : Removes all elements.
addAll(collection)        : Adds all elements from another collection.
removeAll(collection)     : Removes elements also found in another collection.
retainAll(collection)     : Keeps only elements also found in another collection.
toArray()                 : Converts list elements into an array.
Collections.sort(list)    : Sorts elements in natural order.
Collections.reverse(list) : Reverses the current order.

Compile:
    javac ArrayListNotes.java

Run:
    java ArrayListNotes
*/
