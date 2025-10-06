import java.util.*;
import java.util.stream.*;

// Employee class for Part A
class Employee {
    String name;
    int age;
    double salary;

    public Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return String.format("Name: %s | Age: %d | Salary: %.2f", name, age, salary);
    }
}

// Student class for Part B
class Student {
    String name;
    int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }
}

// Product class for Part C
class Product {
    String name;
    double price;
    String category;

    public Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    @Override
    public String toString() {
        return String.format("Name: %s | Category: %s | Price: %.2f", name, category, price);
    }
}

public class practice2 {
    static Scanner sc = new Scanner(System.in);

    // Part A: Sorting Employee Objects using Lambdas
    public static void sortEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Alice", 30, 60000));
        employees.add(new Employee("Bob", 25, 50000));
        employees.add(new Employee("Charlie", 28, 70000));
        employees.add(new Employee("David", 35, 55000));

        System.out.println("\nOriginal List:");
        employees.forEach(System.out::println);

        System.out.println("\nSorted by Name:");
        employees.stream()
                .sorted((e1, e2) -> e1.name.compareTo(e2.name))
                .forEach(System.out::println);

        System.out.println("\nSorted by Age:");
        employees.stream()
                .sorted(Comparator.comparingInt(e -> e.age))
                .forEach(System.out::println);

        System.out.println("\nSorted by Salary (Descending):");
        employees.stream()
                .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary))
                .forEach(System.out::println);
    }

    // Part B: Filtering and Sorting Students using Streams
    public static void filterStudents() {
        List<Student> students = Arrays.asList(
                new Student("Aman", 85),
                new Student("Bina", 65),
                new Student("Chirag", 92),
                new Student("Deepa", 72),
                new Student("Esha", 78)
        );

        System.out.println("\nStudents with marks > 75 sorted by marks:");
        students.stream()
                .filter(s -> s.marks > 75) // filtering
                .sorted(Comparator.comparingInt(s -> s.marks)) // sorting
                .map(s -> s.name) // mapping to names
                .forEach(System.out::println); // display
    }

    // Part C: Stream Operations on Product Dataset
    public static void processProducts() {
        List<Product> products = Arrays.asList(
                new Product("Laptop", 75000, "Electronics"),
                new Product("Phone", 45000, "Electronics"),
                new Product("TV", 60000, "Electronics"),
                new Product("Shirt", 2000, "Clothing"),
                new Product("Jeans", 3000, "Clothing"),
                new Product("Fridge", 40000, "Appliances"),
                new Product("Washing Machine", 35000, "Appliances")
        );

        // Group by category
        System.out.println("\nGrouped by Category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, prodList) -> {
            System.out.println(cat + ": " + prodList);
        });

        // Most expensive product per category
        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxByCat = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));
        maxByCat.forEach((cat, prod) -> {
            System.out.println(cat + ": " + prod.get());
        });

        // Average price of all products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: " + avgPrice);
    }

    // Main Menu
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== Lambda & Stream Tasks =====");
            System.out.println("1. Sort Employees (Lambda)");
            System.out.println("2. Filter Students (Stream)");
            System.out.println("3. Process Products (Stream)");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> sortEmployees();
                case 2 -> filterStudents();
                case 3 -> processProducts();
                case 4 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 4);
    }
}
