public class Solution {

    public static void pushZeroToEnd(int[] arr) {
        int index = 0;
        for(int i=0; i<arr.length; i++) {
            if(arr[i] != 0) {
                arr[index++] = arr[i];
            }
        }

        while(index < arr.length) {
            arr[index++] = 0;
        }
    }
    public static void main(String args[]) {
        int[] arr = {5,4,0,5,0};
        pushZeroToEnd(arr);
        for(int i=0; i<arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }
}
