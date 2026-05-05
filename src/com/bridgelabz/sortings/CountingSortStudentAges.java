package com.bridgelabz.sortings;
public class CountingSortStudentAges {

    public static void main(String[] args) {
        int[] ages = {12, 15, 11, 14, 12, 10, 15};

        countingSort(ages);

        System.out.println("Sorted Ages:");
        for (int age : ages) {
            System.out.print(age + " ");
        }
    }

    public static void countingSort(int[] arr) {
        int min = 10;
        int max = 18;

        int range = max - min + 1;
        int[] count = new int[range];
        int[] output = new int[arr.length];

        // Step 1: Count frequency
        for (int i = 0; i < arr.length; i++) {
            count[arr[i] - min]++;
        }

        // Step 2: Cumulative count
        for (int i = 1; i < range; i++) {
            count[i] += count[i - 1];
        }

        // Step 3: Build output array (stable)
        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[arr[i] - min] - 1] = arr[i];
            count[arr[i] - min]--;
        }

        // copy back
        for (int i = 0; i < arr.length; i++) {
            arr[i] = output[i];
        }
    }
}