JAVA

 JAVA 
PRIMARY CORE CONCEPTS OF OOPS CONCEPTS.
Class: A class is a blueprint or template from which objects are created. It defines the common properties (fields) and behaviors (methods) that all objects of that type will have
Object: An object is an instance of a class and represents a real-world entity


Abstraction: This is the process of hiding the implementation details and only showing the essential features or functionality to the user.

Abstraction (in Java)
Abstraction is about hiding implementation details and exposing only what matters. In Java, you achieve this using:
abstract classes
interfaces
An abstract class can have:
abstract methods (no body)
concrete methods (with implementation)
state (variables)
Interface (in Java)
An interface is a contract—it defines what must be done, not how.
Any class implementing it must provide the logic.

Page Layer Abstraction
public abstract class BasePage {
   public abstract boolean isLoaded();
}
Each page:
public class LoginPage extends BasePage {

   @Override
   public boolean isLoaded() {
       return driver.findElement(username).isDisplayed();
   }
}
Driver Strategy (Interface + Factory Pattern)
public interface WebDriverProvider {
   WebDriver createDriver();
}
Implementations:
public class ChromeDriverProvider implements WebDriverProvider {
   public WebDriver createDriver() {
       return new ChromeDriver();
   }
}
👉 Used in:
DriverFactory.getDriver("chrome");
👉 Benefit:
Supports multiple browsers / cloud providers (BrowserStack, Grid)


**************


Polymorphism in Java is a core object-oriented programming (OOP) concept that allows objects to take on "many forms" and enables a single action  to be performed in different ways. It promotes code reusability, flexibility, and dynamic behavior. 


I use polymorphism when the same method behaves differently based on platform or browser, like Android vs iOS locators or drivers.
Compile Time Polymorphism - Method Overloading 
Run Time Polymorphism - Method Over riding


****************


Inheritance : This is the mechanism by which one class acquires the properties and behaviors (fields and methods) of another class.
The extends keyword is used for inheritance in Java classes. Java supports single, multilevel, and hierarchical inheritance
Java does not support multiple inheritance of classes primarily to maintain simplicity in language design and to prevent the "diamond problem" and other complexities like constructor chaining and field conflicts. 
*****************
Encapsulation:  wrapping data (variables) and the methods that operate on the data into a single unit.
I use encapsulation by keeping page elements and internal logic private and exposing only business-level actions like login() or addToCart().
EX:- ServiceReqestClasses 
The Static keyword in Java is used for memory management and belongs to the class rather than any specific instance.




EXCEPTION HANDLING :-
Exception handling in Java is a mechanism to manage runtime errors and unexpected events, ensuring that a program can continue its normal flow or terminate gracefully. It prevents program crashes by providing a structured way to anticipate and respond to issues like invalid input, network failures, or file errors. 
The Exception Hierarchy
All exceptions and errors in Java are subclasses of the Throwable class. The hierarchy is divided into two main branches: 
Errors: Serious within the Java Virtual Machine (JVM) or system resources (e.g., OutOfMemoryError, StackOverflowError). Programs typically cannot, and should not, attempt to handle these.
Exceptions: Events that a program can catch and handle. They are further divided into two types:
Checked Exceptions: These are checked at compile time, and the compiler forces the programmer to handle them (e.g., IOException, SQLException).
Unchecked Exceptions (Runtime Exceptions): These occur at runtime and do not require explicit handling at compile time (e.g., ArithmeticException, NullPointerException, ArrayIndexOutOfBoundsException). These often indicate programming errors that should be fixed in the code logic. 
Keywords Used in Exception Handling 
Java utilizes several keywords for exception management: 
try: Identifies a block of code where exceptions might occur.
catch: Defines the code to execute if a specific exception is thrown within the try block.
finally: Contains code that always executes after the try and catch blocks, useful for cleanup.
throw: Used to explicitly raise an exception.
throws: Declares the checked exceptions a method might throw, requiring the caller to handle them. 






1.Explain the hierarchy of the Java Collection Framework.
The Java Collection Framework provides a set of interfaces and classes for storing and manipulating groups of data as a single unit. It includes implementations of various data structures, such as lists, sets, queues, and maps, and algorithms for searching, sorting, and manipulating these data structures. Here’s a brief overview:
- Collection Interface: The root interface for all collection classes (excluding Map).
— List Interface: Ordered collection that allows duplicate elements.
— Implementations: ArrayList, LinkedList, Vector
— Set Interface: Collection that does not allow duplicate elements.
— Implementations: HashSet, LinkedHashSet, TreeSet
— Queue Interface: Collection used to hold multiple elements prior to processing.
— Implementations: LinkedList, PriorityQueue, ArrayDeque
— Deque Interface: Double-ended queue that supports element insertion/removal at both ends.
— Implementations: LinkedList, ArrayDeque
- Map Interface: An object that maps keys to values, no duplicate keys allowed.
— Implementations: HashMap, LinkedHashMap, TreeMap, Hashtable, WeakHashMap, IdentityHashMap, ConcurrentHashMap


2. What are the main interfaces in the Collection Framework?
The core interfaces are:
- `Collection`: The root interface representing a group of objects.
- `List`: An ordered collection (sequence) that allows duplicate elements.
- `Set`: A collection that does not allow duplicate elements.
- `Queue`: A collection used to hold multiple elements prior to processing.
- `Map`: An object that maps keys to values.
3. What is the difference between `List`, `Set`, and `Map`?
- `List` allows duplicate elements and maintains the insertion order.
- `Set` does not allow duplicate elements and does not maintain any order (unless it is a `SortedSet`).
- `Map` stores key-value pairs, does not allow duplicate keys, and keys are unique.
4. What are the differences between `ArrayList` and `LinkedList`?
- `ArrayList` uses a dynamic array to store elements, providing fast random access but slower insertions and deletions in the middle of the list.
- `LinkedList` uses a doubly-linked list, providing faster insertions and deletions but slower random access.
5. What is the difference between `HashSet` and `TreeSet`?
- `HashSet` uses a hash table for storage and does not guarantee any order of elements.
- `TreeSet` uses a red-black tree and guarantees that elements are sorted in natural order or by a specified comparator.
6. What are the differences between `HashMap`, `LinkedHashMap`, and `TreeMap`?
- `HashMap` does not maintain any order of its elements.
- `LinkedHashMap` maintains the order of elements in which they were inserted.
- `TreeMap` stores elements in a sorted order, either by natural ordering or a specified comparator.
7. How does `HashMap` work internally?
“HashMap” uses an array of buckets, where each bucket is a linked list. The key’s hash code determines the bucket. In case of collisions, new entries are added to the linked list in the bucket. From Java 8, linked lists are replaced by balanced trees when the bucket size exceeds a certain threshold for better performance.
8. What is the difference between `HashMap` and `Hashtable`?
- `HashMap` is unsynchronized and allows one null key and multiple null values.
- `Hashtable` is synchronized and does not allow null keys or values.
9. What is a `ConcurrentHashMap` and how is it different from `HashMap`?
`ConcurrentHashMap` is a thread-safe implementation of `HashMap`. It allows concurrent read and write operations by dividing the map into segments, reducing lock contention.
10. What are the differences between `Comparable` and `Comparator`?
In Java, both the Comparable and Comparator interfaces are used for sorting objects, but they serve different purposes: Comparable defines a natural, single sorting order within the class itself, while Comparator provides external, custom sorting logic, allowing for multiple sorting criteria without modifying the original class. 

- `Comparable` is an interface that defines a natural ordering of objects by implementing the `compareTo()` method.
- `Comparator` is an interface used to define an external comparison method by implementing the `compare()` method.
11. What is the difference between `ArrayList` and `Vector`?
- `ArrayList` is unsynchronized, making it faster but not thread-safe.
- `Vector` is synchronized, making it thread-safe but slower.
12. What is the `Collection` interface?
`Collection` is the root interface in the collection hierarchy. It represents a group of objects known as elements and includes methods for adding, removing, and querying elements.
13. How do you synchronize a collection in Java?
You can use synchronized wrappers provided by the `Collections` class, such as `Collections.synchronizedList()`, `Collections.synchronizedSet()`, etc., or use concurrent collections from the `java.util.concurrent` package.
14. What is the `Queue` interface and its main implementations?
`Queue` represents a collection designed for holding elements prior to processing. Main implementations include `LinkedList`, `PriorityQueue`, and `ArrayBlockingQueue`.
15. What is the `Set` interface and its main implementations?
`Set` represents a collection that does not allow duplicate elements. Main implementations include `HashSet`, `LinkedHashSet`, and `TreeSet`.
16. What is the difference between `Iterator` and `ListIterator`?
- `Iterator` can traverse the collection in one direction (forward) and allows removal of elements during iteration.
- `ListIterator` extends `Iterator` and can traverse the list in both directions (forward and backward) and allows modification of elements during iteration.





1. How can we achieve Pass by value and Pass by reference in Java?
Java is strictly pass by value.
For primitive types, the actual value is passed.
For objects, a copy of the reference is passed, so changes to object state are reflected, but reassignment is not.
👉 Java does not support true pass by reference.
2. Explain different types of interfaces in the Collection Framework
List – Ordered collection, allows duplicates (ArrayList, LinkedList)
Set – No duplicate elements (HashSet, TreeSet)
Queue – Follows FIFO (PriorityQueue)
Deque – Double-ended queue (ArrayDeque)
Map – Stores key-value pairs (HashMap, TreeMap)
3. Difference between ArrayList and LinkedList. Which is better?
ArrayList uses dynamic array
Fast random access
Slower insert/delete in middle
LinkedList uses doubly linked list
Slow access
Faster insert/delete
👉 ArrayList is better for read-heavy operations, LinkedList for frequent insertions/deletions.







4. Difference between List and Set
List
Allows duplicates
Maintains insertion order
Set
No duplicates
Order not guaranteed (except LinkedHashSet)
5. Difference between HashSet and HashMap
HashSet
Stores only values
No duplicate values
HashMap
Stores key-value pairs
Keys must be unique
👉 Internally, HashSet uses HashMap with a dummy value.
6. Collection vs Collections in Java
Collection
Root interface of Collection Framework
Used to store group of objects
Collections
Utility class
Provides static methods like sort(), reverse(), binarySearch()
7. Difference between Comparable and Comparator 
Comparable
Used for natural ordering
Implemented in the class itself
Method: compareTo()
Comparator
Used for custom sorting
Separate class
Method: compare()
8. Are Array and ArrayList same? If not, how to convert?
Array
Fixed size
Can store primitives
ArrayList
Dynamic size
Stores objects only
Conversion:
List<Integer> list = Arrays.asList(array);
Integer[] arr = list.toArray(new Integer[0]);
9. What is a Generic Class?
A generic class allows type safety and reusability by using parameters.
class Box<T> {
  T value;
}
👉 Avoids ClassCastException at runtime.
10. Difference between Subclass and Inner Class
Subclass
Created using extends
Supports inheritance and polymorphism
Inner Class
Defined inside another class
Used for better encapsulation
11. What is a Singleton Class?
A class that allows only one object throughout the application.
class Singleton {
  private static Singleton instance = new Singleton();
  private Singleton() {}
  public static Singleton getInstance() {
    return instance;
  }
}
Used for logging, configuration, DB connections.





12. Explain Thread Life Cycle & common methods
Life Cycle:
New
Runnable
Running
Waiting / Blocked
Terminated
Common methods:
start() – starts thread
run() – task logic
sleep() – pause execution
join() – wait for thread completion
13. What is Garbage Collection? How to force it?
Garbage Collection automatically removes unused objects from memory.
Handled by JVM
Cannot be forced
Can be requested using System.gc()
👉 JVM decides when to run GC.

Singleton class


public class LazySingleton {
   private static LazySingleton instance;

   private LazySingleton() {
       // private constructor to prevent instantiation
   }

   public static LazySingleton getInstance() {
       if (instance == null) {
           instance = new LazySingleton();
       }
       return instance;
   }
}












The Java Stream API (introduced in Java 8) lets you process collections of data (like List, Set, Map) in a functional, declarative, and readable way.

1. filter()
Used to narrow down a list of elements based on a condition (e.g., finding only visible elements).
2. map()
Used to transform data. A classic example is converting a list of WebElements into a list of their String text values
anyMatch() / allMatch()
Returns a boolean. Perfect for assertions without writing loops.



🔹 Step 1: BaseTest (Parent Class)
public class BaseTest {

   protected WebDriver driver;

   public void setup() {
       driver = DriverFactory.getDriver("chrome");
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
   }
}

🔹 Step 2: Override in ChromeTest (Child Class)
public class ChromeTest extends BaseTest {

   @Override
   public void setup() {

       ChromeOptions options = new ChromeOptions();
       options.addArguments("--disable-notifications");
       options.addArguments("--headless");

       driver = new ChromeDriver(options);
       driver.manage().window().maximize();
   }
}


HashMap internally uses an array of buckets. When we insert a key-value pair, it calculates the key’s hashCode and determines the index using a hashing algorithm. If multiple keys map to the same index, collision handling is done using a LinkedList.


String is immutable , stored in the string constant pool.
String Builder - Mutable and fast, not thread safe.
String Buffer - Mutable and slow, thread safe .


