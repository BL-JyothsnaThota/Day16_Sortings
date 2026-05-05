package com.bridgelabz.sortings;
public class HeapSortSalary {

    public static void main(String[] args) {
        int[] salaries = {50000, 30000, 70000, 20000, 60000};

        heapSort(salaries);

        System.out.println("Sorted Salaries:");
        for (int salary : salaries) {
            System.out.print(salary + " ");
        }
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;

        // Step 1: Build Max Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // Step 2: Extract elements
        for (int i = n - 1; i > 0; i--) {
            // swap root with last
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            // heapify reduced heap
            heapify(arr, i, 0);
        }
    }

    public static void heapify(int[] arr, int n, int i) {
        int largest = i; // root
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        // check left child
        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        // check right child
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        // swap if needed
        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            // recursively heapify
            heapify(arr, n, largest);
        }
    }
}