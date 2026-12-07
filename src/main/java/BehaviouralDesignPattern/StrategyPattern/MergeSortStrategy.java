package BehaviouralDesignPattern.StrategyPattern;

import java.util.Objects;

class MergeSortStrategy implements SortingStrategy {
    @Override
    public void sort(int[] array) {
        Objects.requireNonNull(array, "array must not be null");
        if (array.length < 2) {
            return;
        }

        int[] auxiliary = new int[array.length];
        mergeSort(array, auxiliary, 0, array.length);
    }

    private void mergeSort(int[] array, int[] auxiliary, int start, int end) {
        if (end - start < 2) {
            return;
        }

        int middle = start + (end - start) / 2;
        mergeSort(array, auxiliary, start, middle);
        mergeSort(array, auxiliary, middle, end);
        if (array[middle - 1] <= array[middle]) {
            return;
        }

        int left = start;
        int right = middle;
        int destination = start;
        while (left < middle && right < end) {
            if (array[left] <= array[right]) {
                auxiliary[destination++] = array[left++];
            } else {
                auxiliary[destination++] = array[right++];
            }
        }
        while (left < middle) {
            auxiliary[destination++] = array[left++];
        }
        while (right < end) {
            auxiliary[destination++] = array[right++];
        }
        System.arraycopy(auxiliary, start, array, start, end - start);
    }
}
