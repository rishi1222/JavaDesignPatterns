package BehaviouralDesignPattern.StrategyPattern;

import java.util.Objects;

class BubbleSortStrategy implements SortingStrategy {
    @Override
    public void sort(int[] array) {
        Objects.requireNonNull(array, "array must not be null");

        for (int end = array.length - 1; end > 0; end--) {
            boolean swapped = false;
            for (int index = 0; index < end; index++) {
                if (array[index] > array[index + 1]) {
                    int value = array[index];
                    array[index] = array[index + 1];
                    array[index + 1] = value;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }
}