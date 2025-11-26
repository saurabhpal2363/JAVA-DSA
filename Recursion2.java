// import java.util.HashSet;

public class Recursion2 {
 
    // Tower Of Hanoi =>

    // public static void TowerOfHanoi(int n, String src, String helper, String dest){
    //     if(n == 1){
    //         System.out.println("Transfer Disk "+ n + " From " + src + " to " + dest);
    //         return;
    //     }
    //     TowerOfHanoi(n-1, src, dest, helper);
    //     System.out.println("Transfer Disk "+ n + " From " + src + " to " + dest);
    //     TowerOfHanoi(n-1, helper, src, dest);
    // }
    // public static void main(String args[]){
    //     TowerOfHanoi(2, "S", "H", "D");
    // }

    // Ques1. Reverse a String =>

    // public static void revString(String str, int idx){
    //     if(idx < 0){
    //         return;
    //     }
    //     System.out.println(str.charAt(idx));
    //     revString(str, idx-1);
    // }
    // public static void main(String args[]){
    //     revString("don", 2);
    // }

    // Ques2. Find first and Last Occurance =>

    // public static int first = -1;
    // public static int last = -1;

    // public static void Occurance(String str, char ch, int idx) {
    //     if(idx == str.length()){
    //         System.out.println("First Character is in " + first + " Index");
    //         System.out.println("Last Character is in " + last + " Index");
    //         return;
    //     }
    //     if(str.charAt(idx) == ch){
    //         if(first == -1) {
    //             first = idx;
    //         }
    //         else{
    //             last = idx;
    //         }
    //     }
    //     Occurance(str, ch, idx+1);
        
    // }

    // public static void main(String args[]) {
    //     String str = "yfyaadfdguhiuaabh";
    //     char ch = 'a';
    //     int idx = 0;
    //     Occurance(str, ch, idx);
        
    // }

    // Ques3. Check whether Array is strictly sorted or not

    // public static boolean isSorted(int arr[], int idx) {
    //     if(idx == arr.length-1) {
    //         return true;
    //     }

    //     if(arr[idx] < arr[idx+1]) {
    //         return isSorted(arr, idx+1);
    //     }
    //     else{
    //         return false;
    //     }
    // }
    // public static void main(String args[]) {
    //     int arr[] = {1, 3, 5, 2};
    //     System.out.print(isSorted(arr, 0));
    // }

    // Ques4. Move all 'x' to the end of the string

    // public static void moveAllX(String str, int idx, int count, String newString){
    //     if(idx == str.length()){
    //         for(int i=0; i<count; i++){
    //             newString += 'x';
    //         }
    //         System.out.println(newString);
    //         return;
    //     }

    //     char currChar = str.charAt(idx);
    //     if(currChar == 'x'){
    //         count++;
    //         moveAllX(str, idx+1, count, newString);
    //     }
    //     else{
    //         newString += currChar;
    //         moveAllX(str, idx+1, count, newString);
    //     }
    // }

    // public static void main(String args[]){
    //     String str = "axbcxxd";
    //     moveAllX(str, 0, 0, "");
    // }

    // Ques5. Remove Duplicate in a String

    // public static boolean[] map = new boolean[26];

    // public static void removeDuplicates(String str, int idx, String newString) {
    //     if(idx == str.length()){
    //         System.out.println(newString);
    //         return;
    //     }

    //     char currChar = str.charAt(idx);
    //     if(map[currChar - 'a'] == true) {
    //         removeDuplicates(str, idx+1, newString);
    //     }
    //     else{
    //         newString += currChar;
    //         map[currChar - 'a'] = true;
    //         removeDuplicates(str, idx+1, newString);
    //     }
    // }

    // public static void main(String args[]){
    //     String str = "abbccda";
    //     removeDuplicates(str, 0, "");
    // }

    // Ques6. Print all the subsequences of a string 🤔🤔  Time Complexity O(2^n)

    // public static void subsequences(String str, int idx, String newString) {
    //     if(idx == str.length()) {
    //         System.out.println(newString);
    //         return;
    //     }

    //     char currChar = str.charAt(idx);
        
    //     // to be
    //     subsequences(str, idx+1, newString+currChar);

    //     // or not to be
    //     subsequences(str, idx+1, newString);
    // }

    // public static void main(String args[]) {
    //     String str = "abc";
    //     subsequences(str, 0, "");
    // }

    // Ques6. Print all the unique subsequences of a string 🤔🤔  Time Complexity O(2^n)

    // public static void subsequences(String str, int idx, String newString, HashSet<String>) {
    //     if(idx == str.length()) {
    //         if(set.contains(newString)) {
    //             return;
    //         }
    //         else {
    //             System.out.println(newString);
    //             set.add(newString);
    //             return;
    //         }
    //     }

    //     char currChar = str.charAt(idx);
        
    //     // to be
    //     subsequences(str, idx+1, newString+currChar, set);

    //     // or not to be
    //     subsequences(str, idx+1, newString, set);
    // }

    // public static void main(String args[]) {
    //     String str = "abc";
    //     HashSet<String> set = new HashSet<>();    //Data Structure (DS) 😎
    //     subsequences(str, 0, "", set);
    // }

    // Ques7. Print KeyPad combination

    public static String[] keypad = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};

    public static void printComb(String str, int idx, String combination) {
        if(idx == str.length()) {
            System.out.println(combination);
        }

        char currChar = str.charAt(idx);
        String mapping = keypad[currChar - '0'];

        for(int i=0; i<mapping.length(); i++) {
            printComb(str, idx+1, combination+mapping.charAt(i));
        }
    }

    public static void main(String[] args) {
        String str = "23";
        printComb(str, 0, "");
    }
}
