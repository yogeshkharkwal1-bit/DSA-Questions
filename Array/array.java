package Array;

public class array {
    // Linear Search 
    public static int Linear_Search(int number[],int key){
        for(int i=0;i<=number.length;i++){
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

    
    public static void main(String[] args) {

        int number[] = {2,4,6,8,10,12,14,16,18};
        // int key = 10;

        int answer = largest_num(number);
        System.out.println(answer);
    } 
}
