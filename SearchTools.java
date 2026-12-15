package com.example.maratonsonutablosu.algorithm;

import com.example.maratonsonutablosu.model.Runner;

public class SearchTools {
    public static int inspectedCount = 0;

    // Base case: index reaches array length (not found) or runner bib matches.
    // Problem shrinks by incrementing the index to check the next runner.
    public static int linearSearchByBibRecursive(Runner[] runners, int index, int bibNumber) {
        if (index >= runners.length) {
            return -1;
        }
        inspectedCount++;
        if (runners[index].getBibNumber() == bibNumber) {
            return index;
        }
        return linearSearchByBibRecursive(runners, index + 1, bibNumber);
    }

    // Base case: left pointer exceeds right pointer (not found) or middle runner bib matches.
    // Problem shrinks by halving the search range (left or right half).
    public static int binarySearchByBibRecursive(Runner[] sortedRunners, int left, int right, int bibNumber) {
        if (left > right) {
            return -1;
        }
        int mid = left + (right - left) / 2;
        inspectedCount++;
        int currentBib = sortedRunners[mid].getBibNumber();
        if (currentBib == bibNumber) {
            return mid;
        } else if (currentBib > bibNumber) {
            return binarySearchByBibRecursive(sortedRunners, left, mid - 1, bibNumber);
        } else {
            return binarySearchByBibRecursive(sortedRunners, mid + 1, right, bibNumber);
        }
    }

    // Base case: index reaches array length (not found) or runner name matches.
    // Problem shrinks by incrementing the index to check the next runner.
    public static int linearSearchByNameRecursive(Runner[] runners, int index, String name) {
        if (index >= runners.length) {
            return -1;
        }
        inspectedCount++;
        if (runners[index].getName().equalsIgnoreCase(name)) {
            return index;
        }
        return linearSearchByNameRecursive(runners, index + 1, name);
    }

    // Base case: index reaches array length, returning the fastest runner found so far.
    // Problem shrinks by moving to the next index and updating the fastest runner if needed.
    public static Runner findFastestRunnerRecursive(Runner[] runners, int index, Runner fastest) {
        if (index >= runners.length) {
            return fastest;
        }
        inspectedCount++;
        if (runners[index].getFinishSeconds() < fastest.getFinishSeconds()) {
            fastest = runners[index];
        }
        return findFastestRunnerRecursive(runners, index + 1, fastest);
    }

    // Iterative Linear Search by Name with loop
    public static int linearSearchByName(Runner[] runners, String name) {
        for (int i = 0; i < runners.length; i++) {
            inspectedCount++;
            if (runners[i].getName().equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }
}
