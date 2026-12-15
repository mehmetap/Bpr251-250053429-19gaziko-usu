import java.util.Arrays;

public class Main {
    private static final String STUDENT_NAME = "mehmetcan sütsatan";
    private static final long STUDENT_NUMBER = 250053429L;

    public static void main(String[] args) {
        System.out.println("BPR215 Ödev 2 | "" + mehmetcan +" " | " + 250053429);

        Runner[] runners = RunnerGenerator.generate(1000, STUDENT_NUMBER);

        System.out.println("\nİlk 5 koşucu");
        for (int i = 0; i < 5; i++) {
            System.out.println(runners[i]);
        }

        long total = SearchTools.totalSeconds(runners, 0);
        long averageSeconds = total / runners.length;
        Runner fastestRunner = SearchTools.fastest(runners, 0);
        int alanyaCount = SearchTools.countByCity(runners, 0, "Alanya");

        System.out.println("\nTemel sonuçlar");
        System.out.println("Toplam süre (saniye): " + total);
        System.out.println("Ortalama süre (saniye): " + averageSeconds);
        System.out.println("En hızlı koşucu: " + fastestRunner);
        System.out.println("Alanya'dan koşucu sayısı: " + alanyaCount);

        System.out.println("\nArama sonuçları");
        int existingBib = runners[500].getBibNumber();
        SearchTools.inspectedCount = 0;
        int foundBibIndex = SearchTools.binarySearchByBib(
                runners, existingBib, 0, runners.length - 1);
        printSearchResult("Var olan göğüs numarası " + existingBib,
                foundBibIndex, SearchTools.inspectedCount);

        SearchTools.inspectedCount = 0;
        int missingBibIndex = SearchTools.binarySearchByBib(
                runners, 9999, 0, runners.length - 1);
        printSearchResult("Olmayan göğüs numarası 9999",
                missingBibIndex, SearchTools.inspectedCount);

        String lastRunnerName = runners[runners.length - 1].getName();
        SearchTools.inspectedCount = 0;
        int foundNameIndex = SearchTools.linearSearchByName(runners, lastRunnerName);
        printSearchResult("Son koşucunun adı \"" + lastRunnerName + "\"",
                foundNameIndex, SearchTools.inspectedCount);

        SearchTools.inspectedCount = 0;
        int missingNameIndex = SearchTools.linearSearchByName(runners, "Ali Veli");
        printSearchResult("Olmayan ad \"Ali Veli\"",
                missingNameIndex, SearchTools.inspectedCount);

        runSortingExperiments();
        runStabilityExperiment();
    }

    private static void printSearchResult(String description, int index, int count) {
        System.out.println(description + ": indeks = " + index
                + ", incelenen eleman = " + count);
    }

    private static void runSortingExperiments() {
        int[] sizes = {100, 1000, 10000};

        System.out.println("\nSıralama deneyi");
        System.out.println("Algoritma\tKoşucu sayısı\tKarşılaştırma\tSüre (ms)\tSonuç");

        for (int size : sizes) {
            Runner[] original = RunnerGenerator.generate(size, STUDENT_NUMBER);
            Runner[] expected = original.clone();
            Arrays.sort(expected);

            Runner[] selectionCopy = original.clone();
            Sorter.comparisonCount = 0;
            long start = System.nanoTime();
            Sorter.selectionSort(selectionCopy);
            double elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
            printSortingRow("Selection", size, Sorter.comparisonCount,
                    elapsedMs, selectionCopy, expected);

            Runner[] insertionCopy = original.clone();
            Sorter.comparisonCount = 0;
            start = System.nanoTime();
            Sorter.insertionSort(insertionCopy);
            elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
            printSortingRow("Insertion", size, Sorter.comparisonCount,
                    elapsedMs, insertionCopy, expected);

            Runner[] mergeCopy = original.clone();
            Sorter.comparisonCount = 0;
            start = System.nanoTime();
            Runner[] mergeResult = Sorter.mergeSort(mergeCopy);
            elapsedMs = (System.nanoTime() - start) / 1_000_000.0;
            printSortingRow("Merge", size, Sorter.comparisonCount,
                    elapsedMs, mergeResult, expected);
        }
    }

    private static void printSortingRow(
            String algorithm, int size, long comparisons, double elapsedMs,
            Runner[] result, Runner[] expected) {
        String status = haveSameFinishTimes(result, expected) ? "doğru" : "hatalı";
        System.out.printf("%s\t%d\t%d\t%.3f\t%s%n",
                algorithm, size, comparisons, elapsedMs, status);
    }

    private static boolean haveSameFinishTimes(Runner[] first, Runner[] second) {
        if (first.length != second.length) {
            return false;
        }

        for (int i = 0; i < first.length; i++) {
            if (first[i].getFinishSeconds() != second[i].getFinishSeconds()) {
                return false;
            }
        }

        return true;
    }

    private static void runStabilityExperiment() {
        Runner[] original = {
                new Runner(1001, "Ali", "Alanya", 12000),
                new Runner(1002, "Banu", "Konya", 11000),
                new Runner(1003, "Cem", "Alanya", 12000),
                new Runner(1004, "Duru", "İzmir", 10500),
                new Runner(1005, "Eda", "Antalya", 11000),
                new Runner(1006, "Fatih", "Ankara", 12000),
                new Runner(1007, "Gül", "Manavgat", 10500),
                new Runner(1008, "Hakan", "Alanya", 11000)
        };

        Runner[] selectionCopy = original.clone();
        Sorter.comparisonCount = 0;
        Sorter.selectionSort(selectionCopy);

        Runner[] insertionCopy = original.clone();
        Sorter.comparisonCount = 0;
        Sorter.insertionSort(insertionCopy);

        System.out.println("\nKararlılık deneyi - seçmeli sıralama");
        printRunners(selectionCopy);

        System.out.println("Kararlılık deneyi - eklemeli sıralama");
        printRunners(insertionCopy);
    }

    private static void printRunners(Runner[] runners) {
        for (Runner runner : runners) {
            System.out.println(runner);
        }
    }
}