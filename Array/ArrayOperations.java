package Array;
import java.util.*;

public class ArrayOperations {

    // Linear Search
    public static int linearSearch(int[] number, int key) {
        for (int i = 0; i < number.length; i++) {
            if (number[i] == key) {
                return i;
            }
        }
        return -1;
    }

    // Largest number in the array (supports negative numbers)
    public static int largestNum(int[] number) {
        if (number == null || number.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < number.length; i++) {
            if (number[i] > largest) {
                largest = number[i];
            }
        }
        return largest;
    }

    // Binary Search (assumes array is sorted in ascending order)
    public static int binarySearch(int[] number, int key) {
        int st = 0;
        int end = number.length - 1;

        while (st <= end) {
            int mid = st + (end - st) / 2;

            if (key == number[mid]) {
                return mid;
            }
            if (number[mid] > key) {
                end = mid - 1;
            } else {
                st = mid + 1;
            }
        }
        return -1;
    }

    // Reverse Array in place and print
    public static void reverseArray(int[] num) {
        int st = 0;
        int end = num.length - 1;

        while (st < end) {
            int temp = num[end];
            num[end] = num[st];
            num[st] = temp;

            st++;
            end--;
        }

        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println();
    }

    // Pairs in an array
    public static void pairsArray(int[] num) {
        for (int i = 0; i < num.length; i++) {
            int curr = num[i];
            for (int j = i + 1; j < num.length; j++) {
                System.out.print("[" + curr + "," + num[j] + "]");
            }
            System.out.println();
        }
    }

    // Print Subarrays (fixed k <= j so single-element and end elements are included)
    public static void subArray(int[] num) {
        for (int i = 0; i < num.length; i++) {
            for (int j = i; j < num.length; j++) {
                System.out.print("[");
                for (int k = i; k <= j; k++) {
                    System.out.print(num[k]);
                    if (k < j) {
                        System.out.print(", ");
                    }
                }
                System.out.print("] ");
            }
            System.out.println();
        }
        System.out.println();
    }

    // prorgam that helps to find the sum of the previous subarray elements 
    public static void seriesOfSumArray(int[] num) {
        int curr_sum = 0;
        for (int i = 0; i < num.length; i++) {
            for (int j = i; j < num.length; j++) {
                curr_sum = 0;
                System.out.print("[");
                for (int k = i; k <= j; k++) {
                    curr_sum += num[k];
                    System.out.print(curr_sum);
                    if (k < j) {
                        System.out.print(", ");
                    }
                }
                System.out.print("] ");
            }
            System.out.println();
        }
        System.out.println();
    }
    
    // program that find the max subarray sum form the  array 
    public static void maxSubArraySum(int[] num) {
        int curr_sum = 0;
        int max_sum = Integer.MIN_VALUE;
        for (int i = 0; i < num.length; i++) {
            for (int j = i; j < num.length; j++) {
                curr_sum = 0;
                for (int k = i; k <= j; k++) {
                    curr_sum += num[k];
                    
                }
                if(max_sum < curr_sum){
                    max_sum = curr_sum;
                }
            }
        }
        System.out.println("Max subarray sum is : " + max_sum);
    }

    public static void prefixArraySum(int[] num) {
        int curr_sum = 0;
        int max_sum = Integer.MIN_VALUE;
        for (int i = 0; i < num.length; i++) {
            if(curr_sum < 0){
                curr_sum = 0;
            }else{
                curr_sum += num[i];
            }
            max_sum = Math.max(curr_sum,max_sum);
        }
        System.out.println("Max subarray sum is : " + max_sum);
    }
    // Trapping Rainwater probllem 
    public static void TrappedWater(int[] height) {

        if(height.length < 3){
            System.out.println("please enter a valid array that size must be greater then or equals to 3");
        }else{
            int trapperWater = 0;
        int[] leftMaxBoundary = new int[height.length];
        leftMaxBoundary[0] = height[0];

        for(int i=1;i<height.length;i++){
            leftMaxBoundary[i] = Math.max(height[i],leftMaxBoundary[i-1]);
        
        }

        int[] rightMaxBoundary = new int[height.length];
        rightMaxBoundary[height.length-1] = height[height.length-1];

        for(int i=height.length-2;i>=0;i--){
            rightMaxBoundary[i] = Math.max(height[i],rightMaxBoundary[i+1]);

        }

        for (int i=0;i<height.length;i++){
            int waterLevel = Math.min(leftMaxBoundary[i],rightMaxBoundary[i]);
            trapperWater += waterLevel - height[i];

        }
        System.out.println(trapperWater);
        }
    }

    public static int stockProfilt(int [] stockPrice ){
        int buyPrise = Integer.MAX_VALUE;
        int Maxporfit = 0;

        for(int i=0;i<stockPrice.length;i++){
            if(buyPrise<stockPrice[i]){
                int profit = stockPrice[i] - buyPrise;
                Maxporfit = Math.max(Maxporfit,profit);
            }else{
                buyPrise = stockPrice[i];
            }
        }

        return buyPrise;
    }

    // Sorting Questions 
    public static void bubblesort(int []array){
        int n = array.length;

        for (int step = 0; step < n - 1; step++) {
            boolean swapped = false;

            for (int j = 0; j < n - 1 - step; j++) {
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }

            // If no two elements were swapped in this pass, the array is sorted
            if (!swapped) {
                if (step == 0) {
                    System.out.println("already sorted");
                }
                break;
            }
        }

        System.err.print("[");
        for(int i=0;i<array.length;i++){
            System.err.print(array[i]+" ");
        }
        System.err.print(" "+"]");

    }

    // Selection Sort 
    public static void selectionSort(int []array){
        for(int i=0;i<array.length-1;i++){
            int minPosition = i;
            for(int j=i+1;j<array.length;j++){
                if(array[minPosition] > array[j]){
                    minPosition = j;
                }

            }
            int temp = array[i];
            array[i] = array[minPosition];
            array[minPosition] = temp;
        }

        System.err.print("[");
        for(int i=0;i<array.length;i++){
            System.err.print(array[i]+" ");
        }
        System.err.print(" "+"]");

    }

    public static void main(String[] args) {
        int[] number = {1,4,2,5,6,9,7};
    

        selectionSort(number);
    }
}