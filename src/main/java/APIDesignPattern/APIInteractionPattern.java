package APIDesignPattern;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class APIInteractionPattern {

    public static <T> List<T> paginate(List<T> items, int offset, int limit) {
        Objects.requireNonNull(items, "items must not be null");
        if (offset < 0) {
            throw new IllegalArgumentException("offset cannot be negative");
        }
        if (limit <= 0) {
            throw new IllegalArgumentException("limit must be positive");
        }
        if (offset >= items.size()) {
            return List.of();
        }

        int end = offset + Math.min(limit, items.size() - offset);
        return new ArrayList<>(items.subList(offset, end));
    }

    public static void main(String[] args) {
        List<String> products = List.of("book", "camera", "headphones", "keyboard");
        System.out.println(paginate(products, 1, 2));
    }
}
