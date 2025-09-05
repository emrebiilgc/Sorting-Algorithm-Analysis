public class Sort {

    public void combSort(int[] A) {
        int gap = A.length;
        double shrink = 1.3;
        boolean sorted = false;

        while (!sorted) {

            gap = (int) Math.max(1, Math.floor(gap / shrink));

            sorted = (gap == 1);

            for (int i = 0; i < A.length - gap; i++) {
                if (A[i] > A[i + gap]) {
                    int temp = A[i];
                    A[i] = A[i + gap];
                    A[i + gap] = temp;

                    sorted = false;
                }
            }
        }
    }

    public void insertionSort(int[] A) {
        for (int j = 1; j < A.length; j++) {
            int key = A[j];
            int i = j - 1;

            while (i >= 0 && A[i] > key) {
                A[i + 1] = A[i];
                i = i - 1;
            }

            A[i + 1] = key;
        }
    }


    public void shakerSort(int[] A) {
        boolean swapped = true;

        while (swapped) {
            swapped = false;

            for (int i = 0; i < A.length - 1; i++) {
                if (A[i] > A[i + 1]) {
                    int temp = A[i];
                    A[i] = A[i + 1];
                    A[i + 1] = temp;

                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }

            swapped = false;

            for (int i = A.length - 2; i >= 0; i--) {
                if (A[i] > A[i + 1]) {
                    int temp = A[i];
                    A[i] = A[i + 1];
                    A[i + 1] = temp;

                    swapped = true;
                }
            }
        }
    }

    public void shellSort(int[] A) {
        int n = A.length;
        int gap = n / 2;

        while (gap > 0) {
            for (int i = gap; i < n; i++) {
                int temp = A[i];
                int j = i;

                while (j >= gap && A[j - gap] > temp) {
                    A[j] = A[j - gap];
                    j = j - gap;
                }

                A[j] = temp;
            }

            gap = gap / 2;
        }
    }


    public void radixSort(int[] A, int d) {
        for (int pos = 1; pos <= d; pos++) {
            A = countingSort(A, pos);
        }
    }

    private int[] countingSort(int[] A, int pos) {
        int size = A.length;
        int[] count = new int[10];
        int[] output = new int[size];

        for (int i = 0; i < size; i++) {
            int digit = getDigit(A[i], pos);
            count[digit]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = size - 1; i >= 0; i--) {
            int digit = getDigit(A[i], pos);
            output[count[digit] - 1] = A[i];
            count[digit]--;
        }

        return output;
    }

    private int getDigit(int number, int pos) {
        return (number / (int) Math.pow(10, pos - 1)) % 10;
    }
}
