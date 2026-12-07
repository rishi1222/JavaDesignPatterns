package BehaviouralDesignPattern.StrategyPattern;

import java.util.Arrays;

public class SortingStrategiesTest {
    private static final SortingStrategy[] STRATEGIES = {
            new BubbleSortStrategy(),
            new MergeSortStrategy(),
            new QuickSortStrategy()
    };

    private static final int[][] INPUTS = {
            {},
            {7},
            {5, 2, 9, 1, 5},
            {1, 2, 3, 4},
            {9, 7, 5, 3, 1},
            {Integer.MAX_VALUE, Integer.MIN_VALUE, 0, -1, 1}
    };

    private static final int[][] EXPECTED = {
            {},
            {7},
            {1, 2, 5, 5, 9},
            {1, 2, 3, 4},
            {1, 3, 5, 7, 9},
            {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE}
    };

    public static void main(String[] args) {
        for (SortingStrategy strategy : STRATEGIES) {
            for (int index = 0; index < INPUTS.length; index++) {
                int[] actual = INPUTS[index].clone();
                strategy.sort(actual);
                if (!Arrays.equals(EXPECTED[index], actual)) {
                    throw new AssertionError(strategy.getClass().getSimpleName()
                            + " failed for " + Arrays.toString(INPUTS[index])
                            + ": got " + Arrays.toString(actual));
                }
            }
            assertNullRejected(strategy);
        }
        System.out.println("All sorting strategy checks passed");
    }

    private static void assertNullRejected(SortingStrategy strategy) {
        try {
            strategy.sort(null);
        } catch (NullPointerException expected) {
            return;
        }
        throw new AssertionError(strategy.getClass().getSimpleName() + " accepted a null array");
    }
}