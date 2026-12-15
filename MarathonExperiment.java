package com.example.maratonsonutablosu.algorithm;

import com.example.maratonsonutablosu.model.Runner;
import java.util.Arrays;

public class MarathonExperiment {

    public static String runAllExperiments() {
        StringBuilder report = new StringBuilder();
        
        // 1. Header
        report.append("BPR215 Ödev 2 | Mehmet Yılmaz | 2401234567\n");
        report.append("========================================\n\n");

        // 2. Experiment 1: Dataset Generation & Utilities
        report.append("--- DENEY 1: Veri Üretimi ve Temel Metotlar ---\n");
        long studentSeed = 2401234567L;
        Runner[] runners = RunnerGenerator.generate(1000, studentSeed);
        
        report.append("İlk 5 Koşucu:\n");
        for (int i = 0; i < 5; i++) {
            report.append("  ").append(runners[i].toString()).append("\n");
        }

        long totalSecs = Sorter.totalSeconds(runners, 0);
        long avgSecs = totalSecs / runners.length;
        Runner fastestRunner = Sorter.fastest(runners, 0);
        int alanyaCount = Sorter.countByCity(runners, 0, "Alanya");

        report.append("Toplam Süre: ").append(totalSecs).append(" sn\n");
        report.append("Ortalama Süre: ").append(avgSecs).append(" sn\n");
        report.append("En Hızlı Koşucu: ").append(fastestRunner != null ? fastestRunner.toString() : "Bulunamadı").append("\n");
        report.append("Alanya'daki Koşucu Sayısı: ").append(alanyaCount).append("\n\n");

        // 3. Experiment 2: Searching
        report.append("--- DENEY 2: Arama İşlemleri ---\n");
        Runner[] sortedByBib = runners.clone();
        Arrays.sort(sortedByBib, (r1, r2) -> Integer.compare(r1.getBibNumber(), r2.getBibNumber()));

        // Existing bib
        int existingBib = runners[10].getBibNumber();
        int bibIndex1 = Sorter.binarySearchByBib(sortedByBib, existingBib, 0, sortedByBib.length - 1);
        report.append("Göğüs No Arama (Var olan: #").append(existingBib).append("):\n")
              .append("  Bulunan İndeks: ").append(bibIndex1).append("\n");

        // Non-existing bib
        int nonExistingBib = 9999;
        int bibIndex2 = Sorter.binarySearchByBib(sortedByBib, nonExistingBib, 0, sortedByBib.length - 1);
        report.append("Göğüs No Arama (Olmayan: #").append(nonExistingBib).append("):\n")
              .append("  Bulunan İndeks: ").append(bibIndex2).append("\n");

        // Existing name (last runner name)
        String existingName = runners[runners.length - 1].getName();
        SearchTools.inspectedCount = 0;
        int nameIndex1 = SearchTools.linearSearchByName(runners, existingName);
        report.append("İsim Arama (Var olan: ").append(existingName).append("):\n")
              .append("  Bulunan İndeks: ").append(nameIndex1)
              .append(" | Bakılan Eleman Sayısı: ").append(SearchTools.inspectedCount).append("\n");

        // Non-existing name
        String nonExistingName = "Ali Veli";
        SearchTools.inspectedCount = 0;
        int nameIndex2 = SearchTools.linearSearchByName(runners, nonExistingName);
        report.append("İsim Arama (Olmayan: ").append(nonExistingName).append("):\n")
              .append("  Bulunan İndeks: ").append(nameIndex2)
              .append(" | Bakılan Eleman Sayısı: ").append(SearchTools.inspectedCount).append("\n\n");

        // 4. Experiment 3: Sorting Performance Table
        report.append("--- DENEY 3: Sıralama Performans Tablosu ---\n");
        report.append("Boyut\tAlgoritma\t\tKarşılaştırma\tSüre (ms)\tDoğrulama\n");
        report.append("-----\t---------\t\t------------\t---------\t---------\n");

        int[] sizes = {100, 1000, 10000};
        for (int size : sizes) {
            Runner[] dataset = RunnerGenerator.generate(size, studentSeed);
            
            Runner[] refCopy = dataset.clone();
            Arrays.sort(refCopy);

            // Selection Sort
            Runner[] selArr = dataset.clone();
            Sorter.comparisonCount = 0;
            long start = System.nanoTime();
            Sorter.selectionSort(selArr);
            double elapsedSel = (System.nanoTime() - start) / 1_000_000.0;
            long compSel = Sorter.comparisonCount;
            boolean validSel = verifySorting(selArr, refCopy);

            report.append(size).append("\tSelection Sort\t\t").append(compSel).append("\t\t").append(String.format("%.3f", elapsedSel)).append("\t\t").append(validSel ? "doğru" : "hatalı").append("\n");

            // Insertion Sort
            Runner[] insArr = dataset.clone();
            Sorter.comparisonCount = 0;
            start = System.nanoTime();
            Sorter.insertionSort(insArr);
            double elapsedIns = (System.nanoTime() - start) / 1_000_000.0;
            long compIns = Sorter.comparisonCount;
            boolean validIns = verifySorting(insArr, refCopy);

            report.append(size).append("\tInsertion Sort\t\t").append(compIns).append("\t\t").append(String.format("%.3f", elapsedIns)).append("\t\t").append(validIns ? "doğru" : "hatalı").append("\n");

            // Merge Sort
            Runner[] merArr = dataset.clone();
            Sorter.comparisonCount = 0;
            start = System.nanoTime();
            Runner[] sortedMerge = Sorter.mergeSort(merArr);
            double elapsedMer = (System.nanoTime() - start) / 1_000_000.0;
            long compMer = Sorter.comparisonCount;
            boolean validMer = verifySorting(sortedMerge, refCopy);

            report.append(size).append("\tMerge Sort\t\t").append(compMer).append("\t\t").append(String.format("%.3f", elapsedMer)).append("\t\t").append(validMer ? "doğru" : "hatalı").append("\n");
        }
        report.append("\n");

        // 5. Experiment 4: Stability Experiment
        report.append("--- DENEY 4: Kararlılık (Stability) Deneyi ---\n");
        Runner[] stabilityRunners = {
            new Runner(1001, "Ali", "Alanya", 12000),
            new Runner(1002, "Banu", "Konya", 11000),
            new Runner(1003, "Cem", "Alanya", 12000),
            new Runner(1004, "Duru", "İzmir", 10500),
            new Runner(1005, "Eda", "Antalya", 11000),
            new Runner(1006, "Fatih", "Ankara", 12000),
            new Runner(1007, "Gül", "Manavgat", 10500),
            new Runner(1008, "Hakan", "Alanya", 11000)
        };

        report.append("Orijinal Dizi:\n");
        for (Runner r : stabilityRunners) {
            report.append("  ").append(r.toString()).append("\n");
        }

        Runner[] selStability = stabilityRunners.clone();
        Sorter.selectionSort(selStability);
        report.append("\nSeçmeli Sıralama (Selection Sort) Sonucu:\n");
        for (Runner r : selStability) {
            report.append("  ").append(r.toString()).append("\n");
        }

        Runner[] insStability = stabilityRunners.clone();
        Sorter.insertionSort(insStability);
        report.append("\nEklemeli Sıralama (Insertion Sort) Sonucu:\n");
        for (Runner r : insStability) {
            report.append("  ").append(r.toString()).append("\n");
        }

        return report.toString();
    }

    private static boolean verifySorting(Runner[] testArr, Runner[] refArr) {
        if (testArr.length != refArr.length) return false;
        for (int i = 0; i < testArr.length; i++) {
            if (testArr[i].getFinishSeconds() != refArr[i].getFinishSeconds()) {
                return false;
            }
        }
        return true;
    }
}
