package com.example.maratonsonutablosu.algorithm;

import com.example.maratonsonutablosu.model.Runner;

public class Sorter {
    public static long comparisonCount = 0;

    private static boolean isGreater(Runner left, Runner right) {
        comparisonCount++;
        return left.compareTo(right) > 0;
    }

    private static boolean isLessOrEqual(Runner left, Runner right) {
        comparisonCount++;
        return left.compareTo(right) <= 0;
    }

    public static void selectionSort(Runner[] runners) {
        int n = runners.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (isGreater(runners[minIdx], runners[j])) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Runner temp = runners[minIdx];
                runners[minIdx] = runners[i];
                runners[i] = temp;
            }
        }
    }

    public static void insertionSort(Runner[] runners) {
        int n = runners.length;
        for (int i = 1; i < n; i++) {
            Runner key = runners[i];
            int j = i - 1;
            while (j >= 0 && isGreater(runners[j], key)) {
                runners[j + 1] = runners[j];
                j = j - 1;
            }
            runners[j + 1] = key;
        }
    }

    public static Runner[] mergeSort(Runner[] runners) {
        if (runners.length <= 1) {
            return runners;
        }
        int mid = runners.length / 2;
        Runner[] left = new Runner[mid];
        Runner[] right = new Runner[runners.length - mid];

        System.arraycopy(runners, 0, left, 0, mid);
        System.arraycopy(runners, mid, right, 0, runners.length - mid);

        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);
    }

    private static Runner[] merge(Runner[] left, Runner[] right) {
        Runner[] result = new Runner[left.length + right.length];
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            if (isLessOrEqual(left[i], right[j])) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        while (i < left.length) {
            result[k++] = left[i++];
        }

        while (j < right.length) {
            result[k++] = right[j++];
        }

        return result;
    }

    public static long totalSeconds(Runner[] runners, int index) {
        if (index >= runners.length) {
            return 0;
        }
        return runners[index].getFinishSeconds() + totalSeconds(runners, index + 1);
    }

    public static Runner fastest(Runner[] runners, int index) {
        if (index >= runners.length) {
            return null;
        }
        if (index == runners.length - 1) {
            return runners[index];
        }
        Runner nextFastest = fastest(runners, index + 1);
        if (isLessOrEqual(runners[index], nextFastest)) {
            return runners[index];
        } else {
            return nextFastest;
        }
    }

    public static int countByCity(Runner[] runners, int index, String city) {
        if (index >= runners.length) {
            return 0;
        }
        int match = (runners[index].getCity() != null && runners[index].getCity().equals(city)) ? 1 : 0;
        return match + countByCity(runners, index + 1, city);
    }

    public static int binarySearchByBib(Runner[] sortedByBib, int bib, int low, int high) {
        if (low > high) {
            return -1;
        }
        int mid = low + (high - low) / 2;
        int currentBib = sortedByBib[mid].getBibNumber();
        if (currentBib == bib) {
            return mid;
        } else if (currentBib > bib) {
            return binarySearchByBib(sortedByBib, bib, low, mid - 1);
        } else {
            return binarySearchByBib(sortedByBib, bib, mid + 1, high);
        }
    }
}
