public class Sorter {
    public static long comparisonCount = 0;

    private static boolean isGreater(Runner left, Runner right) {
        comparisonCount++;
        return left.compareTo(right) > 0;
    }

    public static void selectionSort(Runner[] runners) {
        for (int i = 0; i < runners.length - 1; i++) {
            int smallestIndex = i;

            for (int j = i + 1; j < runners.length; j++) {
                if (isGreater(runners[smallestIndex], runners[j])) {
                    smallestIndex = j;
                }
            }

            Runner temporary = runners[i];
            runners[i] = runners[smallestIndex];
            runners[smallestIndex] = temporary;
        }
    }

    public static void insertionSort(Runner[] runners) {
        for (int i = 1; i < runners.length; i++) {
            Runner currentRunner = runners[i];
            int j = i - 1;

            while (j >= 0 && isGreater(runners[j], currentRunner)) {
                runners[j + 1] = runners[j];
                j--;
            }

            runners[j + 1] = currentRunner;
        }
    }

    public static Runner[] mergeSort(Runner[] runners) {
        if (runners.length <= 1) {
            return runners.clone();
        }

        int middle = runners.length / 2;
        Runner[] leftHalf = new Runner[middle];
        Runner[] rightHalf = new Runner[runners.length - middle];

        for (int i = 0; i < leftHalf.length; i++) {
            leftHalf[i] = runners[i];
        }
        for (int i = 0; i < rightHalf.length; i++) {
            rightHalf[i] = runners[middle + i];
        }

        Runner[] sortedLeft = mergeSort(leftHalf);
        Runner[] sortedRight = mergeSort(rightHalf);
        return merge(sortedLeft, sortedRight);
    }

    private static Runner[] merge(Runner[] left, Runner[] right) {
        Runner[] merged = new Runner[left.length + right.length];
        int leftIndex = 0;
        int rightIndex = 0;
        int mergedIndex = 0;

        while (leftIndex < left.length && rightIndex < right.length) {
            if (isGreater(left[leftIndex], right[rightIndex])) {
                merged[mergedIndex] = right[rightIndex];
                rightIndex++;
            } else {
                merged[mergedIndex] = left[leftIndex];
                leftIndex++;
            }
            mergedIndex++;
        }

        while (leftIndex < left.length) {
            merged[mergedIndex] = left[leftIndex];
            leftIndex++;
            mergedIndex++;
        }

        while (rightIndex < right.length) {
            merged[mergedIndex] = right[rightIndex];
            rightIndex++;
            mergedIndex++;
        }

        return merged;
    }
}