package practice;



public class Example {

    public void merge(int[] A, int p, int q, int r) {
       int nL = q - p + 1;
       int nR = r - q;

       int[] L = new int[nL];
       int[] R = new int[nR];

       for (int i = 0; i < nL; i++) {
           L[i] = A[p + i];
       }
       for (int j = 0; j < nR; j++) {
           R[j] = A[q + j + 1];
       }

       int i = 0;
       int j = 0;
       int k = p;
       while (i < nL && j < nR) {
           if (L[i] <= R[j]) {
               A[k] = L[i];
               i++;
           } else {
               A[k] = R[j];
               j++;
           }
           k++;
       }

       while (i < nL) {
           A[k] = L[i];
           i++;
           k++;
       }

       while (j < nR) {
           A[k] = R[j];
           j++;
           k++;
       }

    }


    public void mergeSort(int[] A) {
        if (A == null || A.length <= 1) {
            return;
        }

        mergeSort(A, 0, A.length - 1);
    }

    public void mergeSort(int[] A, int p, int r) {
        if (p < r) {
            int q = (r - p) / 2;
            mergeSort(A, p, q);
            mergeSort(A, q + 1, r);
            merge(A, p, q, r);
        }
    }
}
