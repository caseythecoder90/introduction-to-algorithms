package practice;

public class Practice {

    public void sort(int[] arr, int n) {
        if (arr == null || n <= 1) return;

        for (int i = 1; i < arr.length; i++) {

            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }


    }


}
