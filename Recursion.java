public class Recursion {

    // Ques1. Factorial =>

    // public static int printSum(int num){
    //     if(num == 1 || num == 0){
    //         return 1;
    //     }
    //     int fact_nm1 = printSum(num - 1);
    //     int fact = num * fact_nm1;
    //     return fact;
    // }

    // public static void main(String args[]){
    //     System.out.print("Factorial is: ");
    //     System.out.println(printSum(0));
    // }

    // Ques2. Fibbonacci Series =>

    // public static void printFib(int a, int b, int n){
    //     if(n == 0){
    //         return;
    //     }
    //     int c = a + b;
    //     System.out.println(c);
    //     printFib(b, c, n-1);
    // }

    // public static void main(String args[]){
    //     int a = 0, b = 1;
    //     System.out.println(a);
    //     System.out.println(b);
    //     int n = 7;
    //     printFib(a, b, n-2);
    // }

    // Ques3. x^n (stack height = n) =>

    // public static int calcPow(int x, int n){
    //     if(n == 0){
    //         return 1;
    //     }
    //     if(x == 0){
    //         return 0;
    //     }
    //     int xPownm1 = calcPow(x, n-1);
    //     int xPown = x * xPownm1;
    //     return xPown;
    // }

    // public static void main(String args[]){
    //     int x = 2;
    //     int n = 5;
    //     int ans = calcPow(x, n);
    //     System.out.println(ans);
    // }

    // Ques3. x^n (stack height = logn) =>

    public static int calcPow(int x, int n){
        if(n == 0){
            return 1;
        }
        if(x == 0){
            return 0;
        }
        // if n is even
        if(n % 2 == 0){
            return calcPow(x, n/2) * calcPow(x, n/2);
        }
        else{ //if n is odd 
            return calcPow(x, n/2) * calcPow(x, n/2) * x;
        }
    }

    public static void main(String args[]){
        int x = 2;
        int n = 5;
        int ans = calcPow(x, n);
        System.out.println(ans);
    }
}
