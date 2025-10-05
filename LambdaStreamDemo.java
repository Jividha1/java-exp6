import java.util.*;
import java.util.stream.*;
import java.util.Comparator;

class Employee {
    String name;
    int age;
    double salary;

    Employee(String name, int age, double salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    public String toString() {
        return name + " (Age: " + age + ", Salary: " + salary + ")";
    }
}

class Student {
    String name;
    double marks;

    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " (" + marks + "%)";
    }
}

class Product {
    String name;
    double price;
    String category;

    Product(String name, double price, String category) {
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public String toString() {
        return name + " - " + category + " ($" + price + ")";
    }
}

public class LambdaStreamDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Sort Employee Objects (Lambda)");
            System.out.println("2. Filter & Sort Students (Stream)");
            System.out.println("3. Stream Operations on Products");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sortEmployees();
                    break;
                case 2:
                    filterAndSortStudents();
                    break;
                case 3:
                    productStreamOperations();
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // ---------- Part (a): Sorting Employees ----------
    public static void sortEmployees() {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Riya", 25, 60000));
        employees.add(new Employee("Amit", 30, 55000));
        employees.add(new Employee("Neha", 22, 50000));
        employees.add(new Employee("Karan", 28, 75000));

        System.out.println("\nOriginal Employee List:");
        employees.forEach(System.out::println);

        System.out.println("\nSorted by Name (Alphabetically):");
        employees.stream()
                .sorted((e1, e2) -> e1.name.compareTo(e2.name))
                .forEach(System.out::println);

        System.out.println("\nSorted by Age (Ascending):");
        employees.stream()
                .sorted(Comparator.comparingInt(e -> e.age))
                .forEach(System.out::println);

        System.out.println("\nSorted by Salary (Descending):");
        employees.stream()
                .sorted((e1, e2) -> Double.compare(e2.salary, e1.salary))
                .forEach(System.out::println);
    }

    // ---------- Part (b): Filtering & Sorting Students ----------
    public static void filterAndSortStudents() {
        List<Student> students = Arrays.asList(
                new Student("Karan", 92),
                new Student("Rohan", 70),
                new Student("Ananya", 85),
                new Student("Mehul", 78),
                new Student("Simran", 65)
        );

        System.out.println("\nStudents Scoring Above 75% (Sorted by Marks):");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted(Comparator.comparingDouble(s -> s.marks))
                .map(s -> s.name + " (" + s.marks + "%)")
                .forEach(System.out::println);
    }

    // ---------- Part (c): Stream Operations on Products ----------
    public static void productStreamOperations() {
        List<Product> products = Arrays.asList(
                new Product("Laptop", 85000, "Electronics"),
                new Product("Phone", 60000, "Electronics"),
                new Product("Shirt", 1200, "Clothing"),
                new Product("Jeans", 2500, "Clothing"),
                new Product("Refrigerator", 50000, "Appliances"),
                new Product("Microwave", 15000, "Appliances")
        );

        // Group by category
        System.out.println("\nProducts Grouped by Category:");
        Map<String, List<Product>> grouped = products.stream()
                .collect(Collectors.groupingBy(p -> p.category));
        grouped.forEach((cat, list) -> {
            System.out.println(cat + ": " + list);
        });

        // Most expensive product in each category
        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxByCategory = products.stream()
                .collect(Collectors.groupingBy(
                        p -> p.category,
                        Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));
        maxByCategory.forEach((cat, prod) ->
                System.out.println(cat + ": " + prod.orElse(null)));

        // Average price of all products
        double avgPrice = products.stream()
                .collect(Collectors.averagingDouble(p -> p.price));
        System.out.println("\nAverage Price of All Products: " + avgPrice);
    }
}
