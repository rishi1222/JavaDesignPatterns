package APIDesignPattern;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

public class APIServiceImplementationPattern {

    private final ProductRepository repository;
    private final Map<String, String> cache = new HashMap<>();

    public APIServiceImplementationPattern(ProductRepository repository) {
        this.repository = Objects.requireNonNull(repository, "repository must not be null");
    }

    public String getProduct(String productId) {
        Objects.requireNonNull(productId, "productId must not be null");
        if (productId.isBlank()) {
            throw new IllegalArgumentException("productId must not be blank");
        }

        return cache.computeIfAbsent(productId, id -> {
            String product = repository.findById(id);
            if (product == null) {
                throw new NoSuchElementException("No product found for " + id);
            }
            return product;
        });
    }

    @FunctionalInterface
    public interface ProductRepository {
        String findById(String productId);
    }

    public static void main(String[] args) {
        Map<String, String> products = Map.of("SKU-101", "Wireless keyboard");
        AtomicInteger repositoryCalls = new AtomicInteger();
        APIServiceImplementationPattern service = new APIServiceImplementationPattern(productId -> {
            repositoryCalls.incrementAndGet();
            return products.get(productId);
        });

        System.out.println(service.getProduct("SKU-101"));
        System.out.println(service.getProduct("SKU-101"));
        System.out.println("Repository calls: " + repositoryCalls.get());
    }
}
