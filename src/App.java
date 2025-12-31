import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class App {
    public static void main(String[] args) throws Exception {
        List<Product> products = Arrays.asList(
                new Product(1, "Laptop", "75000", "Electronics"),
                new Product(2, "Phone", "40000", "Electronics"),
                new Product(3, "Chair", "5000", "Furniture"),
                new Product(4, "Table", "15000", "Furniture"),
                new Product(5, "Headphones", "3000", "Electronics"));

        // total price
        double total = products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
        System.out.println("Total Price : " + total);

        // average price
        double average = products.stream()
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0);
        System.out.println("Average Price : " + average);

        // max price
        double max = products.stream()
                .mapToDouble(Product::getPrice)
                .max()
                .orElse(0);
        System.out.println("Max Price : " + max);

        // 1. filter by price
        System.out.println("Products with price > 20000:");
        List<Product> filteredByPrice = products.stream()
                .filter(prod -> prod.getPrice() > 20000)
                .collect(Collectors.toList());

        filteredByPrice.forEach(prod -> System.out.println(prod));
        System.out.println();

        // 2. Filtering by category
        System.out.println("Electronics products:");
        Set<Product> elecProds = products.stream()
                .filter(prod -> prod.getCategory().equals("Electronics"))
                .collect(Collectors.toSet());
        elecProds.forEach(prod -> System.out.println(prod));
        System.out.println();

        // 3. Sorting by price (Ascending)
        System.out.println("Sorted by price (Ascending):");
        products.stream()
                .sorted(Comparator.comparing(Product::getPrice))
                .forEach(prod -> System.out.println(prod));
        System.out.println();

        // 4. Sorting by price (Descending)
        System.out.println("Sorted by price (Descending):");
        products.stream()
                .sorted(Comparator.comparing(Product::getPrice).reversed())
                .forEach(prod -> System.out.println(prod));
        System.out.println();

        // 5. Sorting by name
        System.out.println("Sorted by name:");
        products.stream()
                .sorted(Comparator.comparing(Product::getName).reversed())
                .forEach(prod -> System.out.println(prod));
        System.out.println();

        // 6. Comparator chaining (Category + Price)
        System.out.println("Sorted by category, then price:");
        products.stream()
                .sorted(Comparator.comparing(Product::getCategory)
                        .thenComparing(Product::getPrice)
                        .thenComparing(Product::getName)
                        .reversed())
                .forEach(prod -> System.out.println(prod));

        System.out.println();

        // 7. Collect filtered result into a List
        System.out.println("Names of products(toUpper()) with price < 20000:");
        List<String> prods = products.stream()
                .filter(prod -> prod.getPrice() < 20000)
                .map(prod -> prod.getName().toUpperCase())
                .collect(Collectors.toList());
        prods.forEach(System.out::println);
        System.out.println();

        // 8. group by category
        System.out.println("Products grouped by category:");
        Map<String, List<Product>> groupedByCategory = products.stream()
                .collect(Collectors.groupingBy(Product::getCategory));

        for (Map.Entry<String, List<Product>> entry : groupedByCategory.entrySet()) {
            System.out.println(entry.getKey() + " : ");
            entry.getValue().forEach(System.out::println);
        }
        // groupedByCategory.forEach((category, prodsInCat) -> {
        // System.out.println("Category : " + category);
        // prodsInCat.forEach(System.out::println);
        // });
    }
}
