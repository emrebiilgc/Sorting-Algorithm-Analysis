import java.io.*;
import java.util.*;
import java.util.function.Consumer;
import org.knowm.xchart.*;
import org.knowm.xchart.style.Styler;
import java.io.IOException;
import java.util.Arrays;

public class Main {

    public static List<int[]> loadSubsets(String csvFile, int[] sizes) {
        List<int[]> subsets = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            String line = br.readLine();
            int rowCount = 0;
            int maxRows = sizes[sizes.length - 1];
            List<Integer> durations = new ArrayList<>();

            while ((line = br.readLine()) != null && rowCount < maxRows) {
                String[] data = line.split(",");
                durations.add(Integer.parseInt(data[2].trim()));
                rowCount++;
            }

            for (int size : sizes) {
                subsets.add(durations.subList(0, size).stream().mapToInt(Integer::intValue).toArray());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return subsets;
    }

    public static long measureSortingTime(int[] array, Consumer<int[]> sortingAlgorithm) {
        int repeat = 10;
        long totalTime = 0;

        for (int i = 0; i < 3; i++) {
            sortingAlgorithm.accept(array.clone());
        }

        for (int i = 0; i < repeat; i++) {
            int[] tempArray = array.clone();
            long startTime = System.nanoTime();
            sortingAlgorithm.accept(tempArray);
            long endTime = System.nanoTime();
            totalTime += (endTime - startTime);
        }

        return (totalTime / repeat) / 1_000_000;
    }

    public static void main(String[] args) throws IOException {
        String csvFile = "TrafficFlowDataset.csv";
        int[] sizes = {500, 1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000, 250000};

        List<int[]> subsets = loadSubsets(csvFile, sizes);

        Sort sort = new Sort();

        for (int i = 0; i < sizes.length; i++) {
            int[] data = subsets.get(i);
            System.out.println("Input Size: " + sizes[i]);

            System.out.println("Random Data:");
            runSortingExperiments(data, sort);

            Arrays.sort(data);
            System.out.println("Sorted Data:");
            runSortingExperiments(data, sort);

            reverseArray(data);
            System.out.println("Reversely Sorted Data:");
            runSortingExperiments(data, sort);
        }

        int[] inputAxis = {500, 1000, 2000, 4000, 8000, 16000, 32000, 64000, 128000, 250000};

        double[][] randomData = {
                {0.51, 0.03, 0.06, 0.19, 0.44, 0.81, 1.76, 3.79, 8.51, 16.95},
                {0.44, 0.65, 0.47, 1.75, 6.89, 28.23, 103.44, 403.78, 1699.31, 7137.49},
                {0.76, 1.18, 1.70, 6.55, 25.85, 105.37, 393.92, 2422.14, 12458.25, 57661.36},
                {0.38, 0.14, 0.13, 0.29, 0.66, 1.32, 2.94, 6.73, 15.91, 27.72},
                {0.66, 0.30, 0.57, 1.14, 2.29, 4.29, 9.49, 17.81, 37.57, 73.02}
        };

        double[][] sortedData = {
                {0.06, 0.01, 0.02, 0.03, 0.08, 0.17, 0.36, 0.77, 1.81, 3.57},
                {0.02, 0.01, 0.01, 0.00, 0.01, 0.02, 0.04, 0.07, 0.15, 0.25},
                {0.01, 0.01, 0.01, 0.00, 0.00, 0.01, 0.02, 0.03, 0.06, 0.09},
                {0.07, 0.08, 0.02, 0.04, 0.10, 0.18, 0.39, 0.83, 1.90, 3.66},
                {0.19, 0.29, 0.57, 1.13, 2.32, 4.39, 8.75, 17.03, 35.47, 67.49}
        };

        double[][] reversedData = {
                {0.13, 0.01, 0.02, 0.05, 0.10, 0.22, 0.45, 0.98, 2.14, 4.44},
                {0.41, 0.72, 0.85, 3.35, 13.52, 50.58, 201.42, 820.21, 3332.64, 12753.38},
                {0.63, 0.95, 3.73, 14.98, 55.81, 221.75, 884.76, 3652.82, 14722.73, 56586.36},
                {0.03, 0.02, 0.03, 0.06, 0.12, 0.26, 0.56, 1.20, 2.55, 5.13},
                {0.24, 0.28, 0.58, 1.15, 2.13, 4.28, 8.53, 18.27, 36.52, 70.43}
        };

        showAndSaveChart("Reversed Data - Part 1", inputAxis,
                new String[]{"Insertion Sort", "Shaker Sort"},
                new double[][]{
                        reversedData[1],
                        reversedData[2]
                });

        showAndSaveChart("Reversed Data - Part 2", inputAxis,
                new String[]{"Radix Sort", "Shell Sort", "Comb Sort"},
                new double[][]{
                        reversedData[4],
                        reversedData[3],
                        reversedData[0]
                });

        showAndSaveChart("Random Data - Part 1", inputAxis,
                new String[]{"Shaker Sort", "Insertion Sort"},
                new double[][]{
                        randomData[2],
                        randomData[1]
                });

        showAndSaveChart("Random Data - Part 2", inputAxis,
                new String[]{"Radix Sort", "Shell Sort", "Comb Sort"},
                new double[][]{
                        randomData[4],
                        randomData[3],
                        randomData[0]
                });

        // Sorted Data
        showAndSaveChart("Sorted Data - Part 1", inputAxis,
                new String[]{"Radix Sort", "Shell Sort"},
                new double[][]{
                        sortedData[4],
                        sortedData[3]
                });

        showAndSaveChart("Sorted Data - Part 2", inputAxis,
                new String[]{"Comb Sort", "Insertion Sort", "Shaker Sort"},
                new double[][]{
                        sortedData[0],
                        sortedData[1],
                        sortedData[2]
                });



    }

    public static void runSortingExperiments(int[] data, Sort sort) {

        long combSortTime = measureSortingTime(data, sort::combSort);
        System.out.println("Comb Sort: " + combSortTime + " ms");

        long insertionSortTime = measureSortingTime(data, sort::insertionSort);
        System.out.println("Insertion Sort: " + insertionSortTime + " ms");

        long shakerSortTime = measureSortingTime(data, sort::shakerSort);
        System.out.println("Shaker Sort: " + shakerSortTime + " ms");

        long shellSortTime = measureSortingTime(data, sort::shellSort);
        System.out.println("Shell Sort: " + shellSortTime + " ms");

        int maxDigits = getMaxDigits(data);
        long radixSortTime = measureSortingTime(data, arr -> sort.radixSort(arr, maxDigits));
        System.out.println("Radix Sort: " + radixSortTime + " ms");
    }

    private static int getMaxDigits(int[] array) {
        int max = Arrays.stream(array).max().orElse(0);
        return (int) Math.log10(max) + 1;
    }

    private static void reverseArray(int[] array) {
        int left = 0, right = array.length - 1;
        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
    }

    public static void showAndSaveChart(String title, int[] xAxis, String[] algorithmNames, double[][] yAxis) throws IOException {
        XYChart chart = new XYChartBuilder()
                .width(800)
                .height(600)
                .title(title)
                .xAxisTitle("Input Size (N)")
                .yAxisTitle("Time (ms)")
                .build();

        double[] doubleX = Arrays.stream(xAxis).asDoubleStream().toArray();

        chart.getStyler().setLegendPosition(Styler.LegendPosition.OutsideE);
        chart.getStyler().setDefaultSeriesRenderStyle(XYSeries.XYSeriesRenderStyle.Line);

        for (int i = 0; i < yAxis.length; i++) {
            chart.addSeries(algorithmNames[i], doubleX, yAxis[i]);
        }

        BitmapEncoder.saveBitmap(chart, title.replace(" ", "_") + ".png", BitmapEncoder.BitmapFormat.PNG);

        new SwingWrapper<>(chart).displayChart();
    }

}

