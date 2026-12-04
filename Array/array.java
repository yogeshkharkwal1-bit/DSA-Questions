package Array;

public class array {
    // Linear Search 
    public static int Linear_Search(int number[],int key){
        for(int i=0;i<=number.length-1;i++){
            if(number[i] == key){
                return i;
            }
        }
        return -1;
    }

    // Largest number in the array
    public static int largest_num(int number[]){
        int largest = 0;
        for(int i=0;i<=number.length-1;i++){
            if(largest < number[i]){
                largest = number[i];
            }
        }
        return largest;
    }

    // binary search  
    public static int binary_Search(int number[],int key){
        int st =0;
        int end =number.length -1;

        while(st <= end){
            int mid = (st+end)/2;

            if(key == number[mid]){
                return mid;
            }
            if(number[mid] > key){
                end = mid -1;
            }else{
                st = mid+1;
            }
        }
        return -1;

    }
    
    // Array reverse 
    public static void reverse_Array(int num[]){
        int st=0,end=num.length-1;

        // reverse the array 
        while(st < end){

            // swapping 
            int temp = num[end];
            num[end] = num[st];
            num[st] = temp;

            st++;
            end--;

        }
        
        // print the array 
        for (int i=0;i<num.length;i++){
            System.err.print(num[i]+" ");
        }
        System.out.println();
    }

    // Pairs in an array 
    public static void pairsArray(int num[]){
        for(int i=0;i<num.length;i++){
            int curr = num[i];
            for(int j=i+1;j<num.length;j++){
                System.err.print("["+curr+","+num[j]+"]");
            }
            System.out.println();
        }
    }

    // Print Subarrays 
    public static void subArray(int num[]){
        for(int i=0;i<num.length;i++){
            for(int j=i;j<num.length;j++){
                for(int k = i;k<j;k++){
                    System.out.print("[" + num[k] + " " +"]");
                }
            System.out.println();
            }
        System.out.println();
        }
    }


    public static void main(String[] args) {

        int number[] = {2,4,6,8,10,12,14,16,18};

        subArray(number);
        
    } 
}
