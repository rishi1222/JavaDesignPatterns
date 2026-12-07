package BehaviouralDesignPattern.StrategyPattern;

import java.util.Arrays;

public class Client {
    public static void main(String[] args) {
        SortingContext sortingContext = new SortingContext(new BubbleSortStrategy());
        int[] array1 = {5, 2, 9, 1, 5};
        sortingContext.performSort(array1);
        System.out.println("Bubble sort: " + Arrays.toString(array1));

        sortingContext.setSortingStrategy(new MergeSortStrategy());
        int[] array2 = {8, 3, 7, 4, 2};
        sortingContext.performSort(array2);
        System.out.println("Merge sort: " + Arrays.toString(array2));

        sortingContext.setSortingStrategy(new QuickSortStrategy());
        int[] array3 = {6, 1, 3, 9, 5};
        sortingContext.performSort(array3);
        System.out.println("Quick sort: " + Arrays.toString(array3));
    }
}
