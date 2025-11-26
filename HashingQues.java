import java.util.*;

public class HashingQues {

    // Ques1. Majority element n/3

    // public static void majorityElement(int nums[]) {
    //     HashMap<Integer, Integer> map = new HashMap<>();
    //     int n = nums.length;

    //     for(int i=0; i<n; i++) {
    //         if(map.containsKey(nums[i])) {
    //             map.put(nums[i], map.get(nums[i]) + 1);
    //         }
    //         else {
    //             map.put(nums[i], 1);
    //         }
    //     }

    //     for(int key : map.keySet()) {
    //         if(map.get(key) > n/3) {
    //             System.out.println(key);
    //         }
    //     }
    // }
    // public static void main(String args[]) {
    //     int nums[] = {1,2};
    //     majorityElement(nums);
    // }

    // Ques2. Union & Intersection

    // public static int union(int arr1[], int arr2[]) {
    //     HashSet<Integer> set = new HashSet<>();

    //     for(int i=0; i<arr1.length; i++) {
    //         set.add(arr1[i]);
    //     }

    //     for(int i=0; i<arr2.length; i++) {
    //         set.add(arr2[i]);
    //     }

    //     return set.size();
    // }

    // public static int intersection(int arr1[], int arr2[]) {
    //     HashSet<Integer> set = new HashSet<>();
    //     int count = 0;

    //     for(int i=0; i<arr1.length; i++) {
    //         set.add(arr1[i]);
    //     }

    //     for(int j=0; j<arr2.length; j++) {
    //         if(set.contains(arr2[j])) {
    //             count++;
    //             set.remove(arr2[j]);
    //         }
    //     }

    //     return count;
    // }
    // public static void main(String[] args) {
    //     int arr1[] = {7, 3, 9};
    //     int arr2[] = {6, 3, 9, 2, 9, 4};
    //     System.out.println(intersection(arr1, arr2));
    // }

    // Ques3. Find Itenerary

    // public static String getStart(HashMap<String, String> tick) {
    //     HashMap<String, String> revMap = new HashMap<>();

    //     for(String key : tick.keySet()) {
    //         revMap.put(tick.get(key), key);
    //     }

    //     for(String key : tick.keySet()) {
    //         if(!revMap.containsKey(key)) {
    //             return key;
    //         }
    //     }

    //     return null;
    // }
    // public static void main(String[] args) {
    //     HashMap<String, String> tickets = new HashMap<>();
    //     tickets.put("Chennai", "Bangaluru");
    //     tickets.put("Mumbai", "Delhi");
    //     tickets.put("Goa", "Chennai");
    //     tickets.put("Delhi", "Goa");

    //     String start = getStart(tickets);

    //     while(tickets.containsKey(start)) {
    //         System.out.print(start + " -> ");
    //         start = tickets.get(start);
    //     }

    //     System.out.print(start);
    // }

    // Ques4. Subarray Sum equal to k

    public static void main(String[] args) {
        int arr[] = {10, 2, -2, -20, 10};
        int k = -10;
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0, 1);
        int ans = 0;
        int sum = 0;
        
        for(int j=0; j<arr.length; j++) {
            sum += arr[j];

            if(map.containsKey(sum-k)) {
                ans += map.get(sum-k);
            }

            if(map.containsKey(sum)) {
                map.put(sum, map.get(sum) + 1);
            }
            else {
                map.put(sum, 1);
            }
        }

        System.out.println(ans);
    }
}
