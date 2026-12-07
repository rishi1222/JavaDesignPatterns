package BehaviouralDesignPattern.StrategyPattern;

import java.util.Objects;

class QuickSortStrategy implements SortingStrategy {
    @Override
    public void sort(int[] array) {
        Objects.requireNonNull(array, "array must not be null");
        quickSort(array, 0, array.length - 1);
    }

    private void quickSort(int[] array, int left, int right) {
        while (left < right) {
            int pivot = array[left + (right - left) / 2];
            int lower = left;
            int current = left;
            int upper = right;

            while (current <= upper) {
                if (array[current] < pivot) {
                    swap(array, lower++, current++);
                } else if (array[current] > pivot) {
                    swap(array, current, upper--);
                } else {
                    current++;
                }
            }

            if (lower - left < right - upper) {
                quickSort(array, left, lower - 1);
                left = upper + 1;
            } else {
                quickSort(array, upper + 1, right);
                right = lower - 1;
            }
        }
    }

    private void swap(int[] array, int first, int second) {
        int value = array[first];
        array[first] = array[second];
        array[second] = value;
    }
}