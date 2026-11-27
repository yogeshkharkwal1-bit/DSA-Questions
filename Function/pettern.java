public class pettern{
    // starpattern 
    public static void star_pettern(int n,char ch){
        n = 4;
        ch = 'a';
        for(int i = 1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
        
    }
    // this is the function that print the number pettern in the given rows and columns
    public static void num_pettern(int n,int num){
        n = 4;
        num = 1;
        for(int i = 1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(num);
                num++;
            }
            System.out.println();
        }
        
    }
    // this is the function that print the hollow pettern of the given rows and columns
    public static void hollow_pettern(int tot_raw,int tot_col){

        for (int i=1;i<=tot_raw;i++){
            for(int j=1;j<=tot_col;j++){
                if(i==1 || i==tot_raw || j==1 || j==tot_col){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
                
            }
            System.out.println();
        }
    }  
    // inverted roated half peramed 
    public static void inverted_peramed(int n){
        for(int i =1 ;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");  
            }
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    // num pettern peramed that print the number in the peramed shape
    public static void inverted_num_peramed(int n){
        for(int i=1 ;i<=n;i++){
            for(int j=1;j<=(n+1)-i;j++){
                System.out.print(j);  
            }
            System.out.println();
        }
    }
    // 0-1 shape triangle shape 
    public static void zero_one_shape(int n){
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1");
                }else{
                    System.out.print("0");
                }

            }
            System.out.println();
        }
    }
    // Butterfly shape 
    public static void butterfly_shape(int n){
        for(int i=1;i<=n/2;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=n-(2*i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n/2;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=n-(2*i);j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();

        }

    }
    public static void main(String args[]) {
        // call the function here 
        butterfly_shape(10);
    }
}