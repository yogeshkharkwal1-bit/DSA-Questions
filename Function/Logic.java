import java.util.*;

public class Logic {
    // factorial of the n number 
    public static int  factorial(int n){

        if(n<0){
            System.out.print("please enter a positive number");
        }

        if(n==0 || n==1){
            System.out.print("the fact of 0 and 1 is 1");
        }

        int fact = 1;

        for (int i=n;i>=1;i--){
            fact = fact*i;
        }

        // System.out.println("The factorial of the number is :" + fact);
        return fact;
    }

    // sum of the all numbers 
    public static int  sumOfAll(int n){

        if(n<=0){
            System.out.print("please enter a positive number");
        }

        int sum = 0;

        for (int i=n;i>=1;i--){
            sum = sum+i;
        }

        // System.out.println("The factorial of the number is :" + fact);
        return sum;
    }

    // binary to decimal 
    public static void BTD(int num){
        int n = num;
        String numStr = String.valueOf(n);
        int pow = 0;
        int dec = 0;
        int LD = 0;

        for (int i = 1;i<=numStr.length();i++){
            LD = n%10;
            dec = dec + (LD* (int) Math.pow(2,pow));
            n = n/10;
            pow++;
        }

        System.out.println(dec);

    }

    // decimal to binary
    public static void DTB(int num){
        int n = num;
        int pow = 0;
        int binary = 0;
        
        while(n >0 ){
        
            int reminder = n%2;
            binary = binary + (reminder* (int) Math.pow(10,pow));
            pow++;
            n = n/2;
        
        }

        System.out.println(binary);

    }

    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        // call the function heree 

    }
}