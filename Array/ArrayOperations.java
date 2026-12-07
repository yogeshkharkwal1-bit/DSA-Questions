package Array;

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

    public static void main(String[] args) {
        int[] number = {-2,-3,4,-1,-2,1,5,-3};

        maxSubArraySum(number);
    }
}