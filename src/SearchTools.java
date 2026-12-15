public class SearchTools {
    public static int inspectedCount = 0;

    // Base case: the index is past the last runner, so no time remains to add.
    // Each call advances one index and adds that runner's time to the remaining sum.
    public static long totalSeconds(Runner[] runners, int index) {
        if (index >= runners.length) {
            return 0L;
        }

        return runners[index].getFinishSeconds()
                + totalSeconds(runners, index + 1);
    }

    // Base case: the last runner in the range is the only remaining candidate.
    // Each call advances one index and keeps the faster of this runner and the rest.
    public static Runner fastest(Runner[] runners, int index) {
        if (index >= runners.length) {
            return null;
        }
        if (index == runners.length - 1) {
            return runners[index];
        }

        Runner fastestInRest = fastest(runners, index + 1);
        if (runners[index].compareTo(fastestInRest) < 0) {
            return runners[index];
        }
        return fastestInRest;
    }

    // Base case: the index is past the last runner, so there are no matches left.
    // Each call checks one runner and adds one if its city matches.
    public static int countByCity(Runner[] runners, int index, String city) {
        if (index >= runners.length) {
            return 0;
        }

        int matchAtIndex = runners[index].getCity().equals(city) ? 1 : 0;
        return matchAtIndex + countByCity(runners, index + 1, city);
    }

    // Base case: low is greater than high, so the bib number is not in the range.
    // Each call keeps only the half that may contain the bib number.
    public static int binarySearchByBib(
            Runner[] sortedByBib, int bib, int low, int high) {
        if (low > high) {
            return -1;
        }

        int middle = low + (high - low) / 2;
        int currentBib = sortedByBib[middle].getBibNumber();
        inspectedCount++;

        if (currentBib == bib) {
            return middle;
        }
        if (bib < currentBib) {
            return binarySearchByBib(sortedByBib, bib, low, middle - 1);
        }
        return binarySearchByBib(sortedByBib, bib, middle + 1, high);
    }

    public static int linearSearchByName(Runner[] runners, String name) {
        for (int i = 0; i < runners.length; i++) {
            inspectedCount++;
            if (runners[i].getName().equals(name)) {
                return i;
            }
        }

        return -1;
    }
}