package Assignment1;

import java.util.*;

public class Merge {

    public static void merge(int[] arr1, int[] arr2, int n, int m) {

        int gap = n + m;
        gap = (gap / 2) + (gap % 2);

        while (gap > 0) {

            int i = 0;
            int j = gap;

            while (j < n + m) {


                if (i < n && j < n) {
                    if (arr1[i] > arr1[j]) {
                        int temp = arr1[i];
                        arr1[i] = arr1[j];
                        arr1[j] = temp;
                    }
                }

                else if (i < n && j >= n) {
                    if (arr1[i] > arr2[j - n]) {
                        int temp = arr1[i];
                        arr1[i] = arr2[j - n];
                        arr2[j - n] = temp;
                    }
                }

                else {
                    if (arr2[i - n] > arr2[j - n]) {
                        int temp = arr2[i - n];
                        arr2[i - n] = arr2[j - n];
                        arr2[j - n] = temp;
                    }
                }

                i++;
                j++;
            }

            if (gap == 1) break;

            gap = (gap / 2) + (gap % 2);
        }
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {0, 2, 6, 8, 9};

        merge(arr1, arr2, arr1.length, arr2.length);

        System.out.println("arr1: " + Arrays.toString(arr1));
        System.out.println("arr2: " + Arrays.toString(arr2));
    }
}