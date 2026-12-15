import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * HASHMAP COMPLETE NOTES
 *
 * HashMap stores data as KEY-VALUE pairs.
 * It implements the Map interface and belongs to java.util.
 *
 * Example:
 * "101" -> "Amit"
 * "102" -> "Priya"
 *
 * Important characteristics:
 * - Keys must be unique.
 * - Values can be duplicated.
 * - One null key is allowed.
 * - Multiple null values are allowed.
 * - HashMap does not guarantee insertion or sorted order.
 * - It is not synchronized by default.
 *
 * A Map is not a subtype of Collection. It is a separate collection
 * framework interface for key-value mappings.
 */
public class HashMapNotes {

    public static void main(String[] args) {

        // ------------------------------------------------------------
        // 1. CREATING A HASHMAP
        // ------------------------------------------------------------

        // Syntax: HashMap<KeyType, ValueType> map = new HashMap<>();
        HashMap<Integer, String> students = new HashMap<>();

        // Create a HashMap with initial key-value pairs.
        HashMap<String, Integer> studentMarks = new HashMap<>();
        studentMarks.put("Amit", 85);
        studentMarks.put("Priya", 92);
        studentMarks.put("Rahul", 78);

        System.out.println("Initial student marks: " + studentMarks);

        // ------------------------------------------------------------
        // 2. put(key, value)
        // ------------------------------------------------------------

        // DEFINITION:
        // Adds a key-value pair to the map.
        // If the key already exists, its old value is replaced.
        // Returns the previous value for that key, or null if there
        // was no previous mapping.
        students.put(101, "Amit");
        students.put(102, "Priya");
        students.put(103, "Rahul");
        System.out.println("After put(): " + students);

        // Adding an existing key updates its value.
        String oldName = students.put(102, "Priya Sharma");
        System.out.println("Previous value for key 102: " + oldName);
        System.out.println("After updating key 102: " + students);

        // ------------------------------------------------------------
        // 3. get(key)
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns the value associated with the specified key.
        // Returns null if the key has no mapping.
        System.out.println("Student with key 101: " + students.get(101));

        // ------------------------------------------------------------
        // 4. getOrDefault(key, defaultValue)
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns the mapped value if the key exists.
        // Otherwise, returns the supplied default value.
        System.out.println("Key 105: "
                + students.getOrDefault(105, "Student Not Found"));

        // ------------------------------------------------------------
        // 5. containsKey(key)
        // ------------------------------------------------------------

        // DEFINITION:
        // Checks whether the specified key exists in the map.
        // Returns true or false.
        System.out.println("Does key 102 exist? "
                + students.containsKey(102));

        // ------------------------------------------------------------
        // 6. containsValue(value)
        // ------------------------------------------------------------

        // DEFINITION:
        // Checks whether at least one key maps to the specified value.
        // Returns true or false.
        System.out.println("Does Rahul exist as a value? "
                + students.containsValue("Rahul"));

        // ------------------------------------------------------------
        // 7. replace(key, value)
        // ------------------------------------------------------------

        // DEFINITION:
        // Replaces the value for a key only if that key already exists.
        // Returns the old value, or null if the key was not present.
        String replacedValue = students.replace(103, "Rahul Patil");
        System.out.println("Old value for key 103: " + replacedValue);
        System.out.println("After replace(): " + students);

        // replace(key, oldValue, newValue) replaces only if the
        // current value matches oldValue. Returns true if replaced.
        boolean conditionalReplace =
                students.replace(101, "Amit", "Amit Deshmukh");
        System.out.println("Conditional replace successful? "
                + conditionalReplace);

        // ------------------------------------------------------------
        // 8. remove(key)
        // ------------------------------------------------------------

        // DEFINITION:
        // Removes the mapping for the specified key.
        // Returns the value that was associated with the key,
        // or null if no mapping existed.
        String removedStudent = students.remove(102);
        System.out.println("Removed student: " + removedStudent);
        System.out.println("After remove(key): " + students);

        // remove(key, value) removes the mapping only if both
        // the key and value match. Returns true if removed.
        boolean removedPair = students.remove(101, "Amit Deshmukh");
        System.out.println("Was matching key-value pair removed? " + removedPair);
        System.out.println("After remove(key, value): " + students);

        // ------------------------------------------------------------
        // 9. size()
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns the number of key-value mappings in the map.
        System.out.println("Number of mappings: " + students.size());

        // ------------------------------------------------------------
        // 10. isEmpty()
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns true if the map contains no key-value mappings.
        System.out.println("Is students map empty? " + students.isEmpty());

        // ------------------------------------------------------------
        // 11. clear()
        // ------------------------------------------------------------

        // DEFINITION:
        // Removes all key-value mappings from the map.
        // After clear(), size() becomes 0.
        HashMap<Integer, String> temporaryMap = new HashMap<>();
        temporaryMap.put(1, "One");
        temporaryMap.put(2, "Two");
        temporaryMap.clear();
        System.out.println("After clear(): " + temporaryMap);

        // ------------------------------------------------------------
        // 12. keySet()
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns a Set view of all keys in the map.
        // Changes made to the map are reflected in this view.
        System.out.println("All keys: " + studentMarks.keySet());

        // ------------------------------------------------------------
        // 13. values()
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns a Collection view of all values in the map.
        // Values may contain duplicates.
        Collection<Integer> allMarks = studentMarks.values();
        System.out.println("All values: " + allMarks);

        // ------------------------------------------------------------
        // 14. entrySet()
        // ------------------------------------------------------------

        // DEFINITION:
        // Returns a Set view of all key-value pairs as Map.Entry objects.
        // This is commonly used to iterate over both keys and values.
        System.out.println("All key-value pairs:");
        for (Map.Entry<String, Integer> entry : studentMarks.entrySet()) {
            System.out.println("Name: " + entry.getKey()
                    + ", Marks: " + entry.getValue());
        }

        // ------------------------------------------------------------
        // 15. Iterating using keySet()
        // ------------------------------------------------------------

        // Get each key, then use get(key) to retrieve its value.
        System.out.println("Iterating using keySet():");
        for (String name : studentMarks.keySet()) {
            System.out.println(name + " -> " + studentMarks.get(name));
        }

        // ------------------------------------------------------------
        // 16. forEach()
        // ------------------------------------------------------------

        // DEFINITION:
        // Performs the given action for each key-value mapping.
        // The lambda receives the key and its corresponding value.
        System.out.println("Iterating using forEach():");
        studentMarks.forEach((name, marks) ->
                System.out.println(name + " scored " + marks));

        // ------------------------------------------------------------
        // 17. putIfAbsent(key, value)
        // ------------------------------------------------------------

        // DEFINITION:
        // Adds the mapping only if the key is not already mapped
        // to a non-null value. Returns the existing or new value.
        studentMarks.putIfAbsent("Neha", 88);
        studentMarks.putIfAbsent("Amit", 99); // Amit already exists.
        System.out.println("After putIfAbsent(): " + studentMarks);

        // ------------------------------------------------------------
        // 18. putAll(map)
        // ------------------------------------------------------------

        // DEFINITION:
        // Copies all mappings from another Map into this map.
        // If a key already exists, its value is overwritten.
        HashMap<String, Integer> extraMarks = new HashMap<>();
        extraMarks.put("Kiran", 81);
        extraMarks.put("Meera", 95);
        studentMarks.putAll(extraMarks);
        System.out.println("After putAll(): " + studentMarks);

        // ------------------------------------------------------------
        // 19. computeIfAbsent(key, function)
        // ------------------------------------------------------------

        // DEFINITION:
        // Computes a value and inserts it for the key if the key is
        // absent or currently mapped to null. Returns the current/new value.
        HashMap<String, String> countryCodes = new HashMap<>();
        countryCodes.computeIfAbsent("IN", code -> "India");
        countryCodes.computeIfAbsent("US", code -> "United States");
        System.out.println("Country codes: " + countryCodes);

        // ------------------------------------------------------------
        // 20. merge(key, value, function)
        // ------------------------------------------------------------

        // DEFINITION:
        // If the key is absent or mapped to null, associates it with value.
        // Otherwise, combines the old value and supplied value using
        // the given function.
        HashMap<String, Integer> itemCounts = new HashMap<>();
        itemCounts.merge("Pen", 2, Integer::sum);
        itemCounts.merge("Pen", 3, Integer::sum);
        itemCounts.merge("Book", 1, Integer::sum);
        System.out.println("Item counts: " + itemCounts);

        // ------------------------------------------------------------
        // 21. null keys and null values
        // ------------------------------------------------------------

        // DEFINITION:
        // HashMap permits one null key and multiple null values.
        HashMap<String, String> nullableMap = new HashMap<>();
        nullableMap.put(null, "Unknown Key");
        nullableMap.put("A", null);
        nullableMap.put("B", null);
        System.out.println("Map with nulls: " + nullableMap);

        // ------------------------------------------------------------
        // 22. equals()
        // ------------------------------------------------------------

        // DEFINITION:
        // Checks whether two maps contain the same key-value mappings.
        // The comparison does not depend on iteration order.
        HashMap<Integer, String> mapA = new HashMap<>();
        mapA.put(1, "One");
        mapA.put(2, "Two");

        HashMap<Integer, String> mapB = new HashMap<>();
        mapB.put(2, "Two");
        mapB.put(1, "One");

        System.out.println("Are mapA and mapB equal? " + mapA.equals(mapB));

        // ------------------------------------------------------------
        // 23. HashMap vs LinkedHashMap vs TreeMap
        // ------------------------------------------------------------

        // HashMap: no guaranteed iteration order.
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("Banana", 2);
        hashMap.put("Apple", 5);
        hashMap.put("Mango", 3);
        System.out.println("HashMap: " + hashMap);

        // LinkedHashMap: maintains insertion order.
        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("Banana", 2);
        linkedHashMap.put("Apple", 5);
        linkedHashMap.put("Mango", 3);
        System.out.println("LinkedHashMap: " + linkedHashMap);

        // TreeMap: sorts entries by key's natural order by default.
        Map<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Banana", 2);
        treeMap.put("Apple", 5);
        treeMap.put("Mango", 3);
        System.out.println("TreeMap: " + treeMap);

        // ------------------------------------------------------------
        // 24. IMPORTANT: DUPLICATE KEYS AND DUPLICATE VALUES
        // ------------------------------------------------------------

        // A duplicate key updates/replaces its previous value.
        // Duplicate values are allowed for different keys.
        HashMap<Integer, String> example = new HashMap<>();
        example.put(1, "Java");
        example.put(2, "Python");
        example.put(3, "Java"); // Duplicate value is allowed.
        example.put(1, "Spring Boot"); // Key 1's value is replaced.
        System.out.println("Duplicate key/value example: " + example);

        // ------------------------------------------------------------
        // 25. IMPORTANT: MAP IS NOT INDEX-BASED
        // ------------------------------------------------------------

        // HashMap does not provide get(index) or set(index, value).
        // Use get(key) to retrieve a value by its key.
        // Example:
        // example.get(1); // Gets the value associated with key 1.
    }
}

/*
QUICK REVISION TABLE

put(key, value)                   : Adds or updates a key-value mapping.
get(key)                          : Returns the value for a key.
getOrDefault(key, defaultValue)   : Returns value or a default if absent.
containsKey(key)                  : Checks whether a key exists.
containsValue(value)              : Checks whether a value exists.
replace(key, value)               : Replaces value only if key exists.
remove(key)                       : Removes a mapping by key.
remove(key, value)                : Removes only if key and value match.
size()                            : Returns the number of mappings.
isEmpty()                         : Checks whether the map is empty.
clear()                           : Removes all mappings.
keySet()                          : Returns a Set view of keys.
values()                          : Returns a Collection view of values.
entrySet()                        : Returns a Set view of key-value entries.
forEach(action)                   : Performs an action for every mapping.
putIfAbsent(key, value)           : Adds mapping if key is absent or null-mapped.
putAll(map)                       : Copies mappings from another map.
computeIfAbsent(key, function)    : Computes and stores a value if absent/null.
merge(key, value, function)       : Adds or combines a value for a key.
equals(otherMap)                  : Checks whether two maps have same mappings.

HASHMAP vs OTHER MAP TYPES

HashMap       : No guaranteed iteration order.
LinkedHashMap: Maintains insertion order.
TreeMap      : Sorts entries by key.

IMPORTANT POINTS

1. A Map stores data as key-value pairs.
2. Keys are unique; values do not have to be unique.
3. HashMap allows one null key and multiple null values.
4. HashMap does not guarantee insertion order.
5. Use entrySet() when you need both key and value while iterating.
6. HashMap is not index-based: use get(key), not get(index).
7. HashMap is not synchronized by default.

Compile:
    javac HashMapNotes.java

Run:
    java HashMapNotes
*/
