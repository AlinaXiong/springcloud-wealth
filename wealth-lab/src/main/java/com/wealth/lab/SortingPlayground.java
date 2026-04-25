package com.wealth.lab;

import java.util.Arrays;

public class SortingPlayground {

    public static void main(String[] args) {
        int[] source = {8, 3, 5, 1, 9, 2, 5, 7};

        run("冒泡排序", source, SortingPlayground::bubbleSort);
        run("选择排序", source, SortingPlayground::selectionSort);
        run("插入排序", source, SortingPlayground::insertionSort);
        run("快速排序", source, SortingPlayground::quickSort);
        run("归并排序", source, SortingPlayground::mergeSort);
    }

    public static void bubbleSort(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < nums.length - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    swap(nums, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                return;
            }
        }
    }

    public static void selectionSort(int[] nums) {
        for (int i = 0; i < nums.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }
            swap(nums, i, minIndex);
        }
    }

    public static void insertionSort(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            int current = nums[i];
            int j = i - 1;
            while (j >= 0 && nums[j] > current) {
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j + 1] = current;
        }
    }

    public static void quickSort(int[] nums) {
        quickSort(nums, 0, nums.length - 1);
    }

    public static void mergeSort(int[] nums) {
        int[] temp = new int[nums.length];
        mergeSort(nums, 0, nums.length - 1, temp);
    }

    private static void quickSort(int[] nums, int left, int right) {
        if (left >= right) {
            return;
        }
        int pivotIndex = partition(nums, left, right);
        quickSort(nums, left, pivotIndex - 1);
        quickSort(nums, pivotIndex + 1, right);
    }

    private static int partition(int[] nums, int left, int right) {
        int pivot = nums[right];
        int less = left;
        for (int i = left; i < right; i++) {
            if (nums[i] <= pivot) {
                swap(nums, less, i);
                less++;
            }
        }
        swap(nums, less, right);
        return less;
    }

    private static void mergeSort(int[] nums, int left, int right, int[] temp) {
        if (left >= right) {
            return;
        }
        int middle = left + (right - left) / 2;
        mergeSort(nums, left, middle, temp);
        mergeSort(nums, middle + 1, right, temp);
        merge(nums, left, middle, right, temp);
    }

    private static void merge(int[] nums, int left, int middle, int right, int[] temp) {
        int i = left;
        int j = middle + 1;
        int k = left;

        while (i <= middle && j <= right) {
            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            } else {
                temp[k++] = nums[j++];
            }
        }
        while (i <= middle) {
            temp[k++] = nums[i++];
        }
        while (j <= right) {
            temp[k++] = nums[j++];
        }
        for (int index = left; index <= right; index++) {
            nums[index] = temp[index];
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void run(String name, int[] source, SortAlgorithm algorithm) {
        int[] nums = Arrays.copyOf(source, source.length);
        algorithm.sort(nums);
        System.out.println(name + ": " + Arrays.toString(nums));
    }

    @FunctionalInterface
    private interface SortAlgorithm {
        void sort(int[] nums);
    }
}
