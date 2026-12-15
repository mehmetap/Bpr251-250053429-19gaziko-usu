package com.example.maratonsonutablosu.algorithm;

import com.example.maratonsonutablosu.model.Runner;
import com.example.maratonsonutablosu.model.SearchResult;
import com.example.maratonsonutablosu.model.SortResult;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MarathonProcessor {

    public static Runner[] generateSampleRunners(int count, long seed) {
        return RunnerGenerator.generate(count, seed);
    }

    public static SearchResult linearSearchByBib(Runner[] runners, int bibNumber) {
        long startTime = System.nanoTime();
        int comparisons = 0;

        for (int i = 0; i < runners.length; i++) {
            comparisons++;
            if (runners[i].getBibNumber() == bibNumber) {
                long duration = System.nanoTime() - startTime;
                return new SearchResult(runners[i], comparisons, duration, true);
            }
        }

        long duration = System.nanoTime() - startTime;
        return new SearchResult(null, comparisons, duration, false);
    }

    public static SearchResult binarySearchByBib(Runner[] sortedRunners, int bibNumber) {
        long startTime = System.nanoTime();
        int comparisons = 0;
        int left = 0;
        int right = sortedRunners.length - 1;

        while (left <= right) {
            comparisons++;
            int mid = left + (right - left) / 2;
            int currentBib = sortedRunners[mid].getBibNumber();

            if (currentBib == bibNumber) {
                long duration = System.nanoTime() - startTime;
                return new SearchResult(sortedRunners[mid], comparisons, duration, true);
            } else if (currentBib < bibNumber) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        long duration = System.nanoTime() - startTime;
        return new SearchResult(null, comparisons, duration, false);
    }

    public static Runner findFastestRunner(Runner[] runners) {
        if (runners == null || runners.length == 0) return null;
        Runner fastest = runners[0];
        for (int i = 1; i < runners.length; i++) {
            if (runners[i].getFinishSeconds() < fastest.getFinishSeconds()) {
                fastest = runners[i];
            }
        }
        return fastest;
    }

    public static Map<String, Integer> countRunnersByCity(Runner[] runners) {
        Map<String, Integer> cityCounts = new HashMap<>();
        for (Runner runner : runners) {
            String city = runner.getCity();
            Integer count = cityCounts.get(city);
            if (count == null) {
                cityCounts.put(city, 1);
            } else {
                cityCounts.put(city, count + 1);
            }
        }
        return cityCounts;
    }

    public static boolean isSortedByTime(Runner[] runners) {
        for (int i = 0; i < runners.length - 1; i++) {
            if (runners[i].getFinishSeconds() > runners[i + 1].getFinishSeconds()) {
                return false;
            }
        }
        return true;
    }

    public static SortResult bubbleSortByTime(Runner[] runners) {
        Runner[] arr = runners.clone();
        long startTime = System.currentTimeMillis();
        long comparisons = 0;
        long swaps = 0;

        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                comparisons++;
                if (arr[j].getFinishSeconds() > arr[j + 1].getFinishSeconds()) {
                    Runner temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swaps++;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }

        long duration = System.currentTimeMillis() - startTime;
        boolean sorted = isSortedByTime(arr);
        return new SortResult("Bubble Sort", comparisons, swaps, duration, sorted);
    }

    public static SortResult insertionSortByTime(Runner[] runners) {
        Runner[] arr = runners.clone();
        long startTime = System.currentTimeMillis();
        long comparisons = 0;
        long swaps = 0;

        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            Runner key = arr[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++;
                if (arr[j].getFinishSeconds() > key.getFinishSeconds()) {
                    arr[j + 1] = arr[j];
                    swaps++;
                    j = j - 1;
                } else {
                    break;
                }
            }
            arr[j + 1] = key;
        }

        long duration = System.currentTimeMillis() - startTime;
        boolean sorted = isSortedByTime(arr);
        return new SortResult("Insertion Sort", comparisons, swaps, duration, sorted);
    }

    public static SortResult selectionSortByTime(Runner[] runners) {
        Runner[] arr = runners.clone();
        long startTime = System.currentTimeMillis();
        long comparisons = 0;
        long swaps = 0;

        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (arr[j].getFinishSeconds() < arr[minIdx].getFinishSeconds()) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Runner temp = arr[minIdx];
                arr[minIdx] = arr[i];
                arr[i] = temp;
                swaps++;
            }
        }

        long duration = System.currentTimeMillis() - startTime;
        boolean sorted = isSortedByTime(arr);
        return new SortResult("Selection Sort", comparisons, swaps, duration, sorted);
    }

    public static SortResult mergeSortByTime(Runner[] runners) {
        Runner[] arr = runners.clone();
        long startTime = System.currentTimeMillis();
        long[] stats = new long[2];

        mergeSortHelper(arr, 0, arr.length - 1, stats);

        long duration = System.currentTimeMillis() - startTime;
        boolean sorted = isSortedByTime(arr);
        return new SortResult("Merge Sort", stats[0], stats[1], duration, sorted);
    }

    private static void mergeSortHelper(Runner[] arr, int left, int right, long[] stats) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortHelper(arr, left, mid, stats);
            mergeSortHelper(arr, mid + 1, right, stats);
            merge(arr, left, mid, right, stats);
        }
    }

    private static void merge(Runner[] arr, int left, int mid, int right, long[] stats) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Runner[] L = new Runner[n1];
        Runner[] R = new Runner[n2];

        for (int i = 0; i < n1; ++i) L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            stats[0]++;
            if (L[i].getFinishSeconds() <= R[j].getFinishSeconds()) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            stats[1]++;
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
            stats[1]++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
            stats[1]++;
        }
    }

    public static SortResult verifySortWithBuiltInJava(Runner[] runners) {
        Runner[] arr = runners.clone();
        long startTime = System.currentTimeMillis();

        Arrays.sort(arr);

        long duration = System.currentTimeMillis() - startTime;
        boolean sorted = isSortedByTime(arr);
        return new SortResult("Built-in Arrays.sort (Verification)", 0, 0, duration, sorted);
    }
}
