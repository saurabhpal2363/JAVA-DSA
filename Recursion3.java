import java.util.*;
public class Recursion3 {

    // Ques1. Print all Permutation of a String    Time Complexity -> 0(n!)
    
    // public static void printPerm(String str, String permutation) {
    //     if(str.length() == 0) {
    //         System.out.println(permutation);
    //         return;
    //     }

    //     for(int i=0; i<str.length(); i++) {
    //         char currChar = str.charAt(i);
    //         // "abc" => 'bc'
    //         String newStr = str.substring(0, i) + str.substring(i+1);
    //         printPerm(newStr, permutation+currChar);
    //     }
    // }

    // public static void main(String args[]) {
    //     String str = "abc";
    //     printPerm(str, "");
    // }

    // Ques2. Count Total path in maze to move from (0,0) to (n,m)
    //         Rule1 -> Right direction ✔️ 
    //         Rule2 -> Downward directon ✔️

    // public static int countPaths(int i, int j, int m, int n) {
    //     if(i == n || j == m) {
    //         return 0;
    //     }
    //     if(i == n-1 && j == m-1) {
    //         return 1;
    //     }

    //     // move downward 
    //     int downPaths = countPaths(i+1, j, m, n);

    //     // move right 
    //     int rightPaths = countPaths(i, j+1, m, n);

    //     return downPaths + rightPaths;
    // }

    // public static void main(String args[]) {
    //     int m = 3;
    //     int n = 3;
    //     int totalPaths = countPaths(0, 0, m, n);
    //     System.out.println(totalPaths);
    // }

    // Ques3. Place Tiles of size 1 x m in a floor of size m x n

    // public static int placeTiles(int n, int m) {
    //     if(n == m) {
    //         return 2;
    //     }

    //     if(n < m) {
    //         return 1;
    //     }

    //     int vertPlacements = placeTiles(n-m, m);

    //     int horPlacements = placeTiles(n-1, m);

    //     return vertPlacements + horPlacements;
    // }

    // public static void main(String args[]) {
    //     int n = 4;
    //     int m = 2;
    //     System.out.println(placeTiles(n, m));
    // }

    // Ques4. Find the number of ways in which you can invite n people to your party, single or in pairs

    // public static int callGuests(int n) {
    //     if(n <= 1) {
    //         return 1;
    //     }

    //     int ways1 = callGuests(n-1);

    //     int ways2 = (n-1) * callGuests(n-2);

    //     return ways1 + ways2;
    // }

    // public static void main(String[] args) {
    //     int n = 4;
    //     System.out.println(callGuests(n));
    // }

    // Ques5. Print all the subsets of a set of first n natural numbers

    public static void printSubset(ArrayList<Integer> subset) {
        for(int i=0; i<subset.size(); i++) {
            System.out.print(subset.get(i) + " ");
        }
        System.out.println();
    }

    public static void findSubsets(int n, ArrayList<Integer> subset) {
        if(n == 0) {
            printSubset(subset);
            return;
        }
        // add hoga
        subset.add(n);
        findSubsets(n-1, subset);

        // add nhi hoga
        subset.remove(subset.size() - 1);
        findSubsets(n-1, subset);
    }

    public static void main(String[] args) {
        int n = 3;
        ArrayList<Integer> subset = new ArrayList<>();
        findSubsets(n, subset);
    }
}
