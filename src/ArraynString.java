import java.util.*;

public class ArraynString {


    // 1. Closest Number to Zero


    // Brute Force
    public static int closestToZeroBrute(int[] arr) {

        int closest = arr[0];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {

                if (Math.abs(arr[j]) < Math.abs(closest)) {
                    closest = arr[j];
                } else if (Math.abs(arr[j]) == Math.abs(closest)
                        && arr[j] > closest) {
                    closest = arr[j];
                }
            }
        }

        return closest;
    }

    // Optimal
    public static int closestToZeroOptimal(int[] arr) {

        int closest = arr[0];

        for (int i = 1; i < arr.length; i++) {

            int current = arr[i];

            if (Math.abs(current) < Math.abs(closest)) {
                closest = current;
            } else if (Math.abs(current) == Math.abs(closest)
                    && current > closest) {
                closest = current;
            }
        }

        return closest;
    }
    // time complexity of brute force is O(n^2)
    // time complexitty of optimal way is O(n)
    // space is O(1)


    // 2. Is Subsequence


    public static boolean isSubsequence(String s, String t) {

        int i = 0;
        int j = 0;

        while (i < s.length() && j < t.length()) {

            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }

            j++;
        }

        return i == s.length();
    }



    // 3. Summary Ranges

    // Brute Force
    public static List<String> summaryRangesBrute(int[] nums) {

        List<String> result = new ArrayList<>();

        int i = 0;

        while (i < nums.length) {

            int start = nums[i];

            while (i + 1 < nums.length && nums[i + 1] == nums[i] + 1) {
                i++;
            }

            if (start == nums[i]) {
                result.add(String.valueOf(start));
            } else {
                result.add(start + "->" + nums[i]);
            }

            i++;
        }

        return result;
    }

    // Optimal
    public static List<String> summaryRangesOptimal(int[] nums) {

        return summaryRangesBrute(nums);
    }
    // time complexity is O(n)


    // 4. Longest Common Prefix


    // Brute Force
    public static String longestCommonPrefixBrute(String[] strs) {

        if (strs.length == 0)
            return "";

        String prefix = "";

        for (int i = 0; i < strs[0].length(); i++) {

            char ch = strs[0].charAt(i);

            for (int j = 1; j < strs.length; j++) {

                if (i >= strs[j].length() || strs[j].charAt(i) != ch) {
                    return prefix;
                }
            }

            prefix += ch;
        }

        return prefix;
    }

    // Optimal
    public static String longestCommonPrefixOptimal(String[] strs) {

        if (strs.length == 0)
            return "";

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {

            while (!strs[i].startsWith(prefix)) {

                prefix = prefix.substring(0, prefix.length() - 1);

                if (prefix.isEmpty())
                    return "";
            }
        }

        return prefix;
    }
    //


    // 5. Best Time to Buy and Sell Stock


    // Brute Force
    public static int maxProfitBrute(int[] prices) {

        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {

            for (int j = i + 1; j < prices.length; j++) {

                maxProfit = Math.max(maxProfit,
                        prices[j] - prices[i]);
            }
        }

        return maxProfit;
    }

    // Optimal
    public static int maxProfitOptimal(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {

            if (price < minPrice) {
                minPrice = price;
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }

        return maxProfit;
    }
    //time complexity brute force is O(n^2)
    //time complexity optimal way is O(n)


    // Main Method


    public static void main(String[] args) {

        // Closest Number to Zero
        int[] arr = {-4, -2, 1, 4, 8};

        System.out.println("---- Closest Number to Zero ----");
        System.out.println("Brute  : " + closestToZeroBrute(arr));
        System.out.println("Optimal: " + closestToZeroOptimal(arr));

        // Is Subsequence
        System.out.println("---- Is Subsequence ----");
        System.out.println(isSubsequence("abc", "ahbgdc"));

        // Summary Ranges
        int[] nums = {0, 1, 2, 4, 5, 7};

        System.out.println("----Summary Ranges ----");
        System.out.println("Brute  : " + summaryRangesBrute(nums));
        System.out.println("Optimal: " + summaryRangesOptimal(nums));

        // Longest Common Prefix
        String[] words = {"flower", "flow", "flight"};

        System.out.println("---- Longest Common Prefix ----");
        System.out.println("Brute  : " + longestCommonPrefixBrute(words));
        System.out.println("Optimal: " + longestCommonPrefixOptimal(words));

        // Best Time to Buy and Sell Stock
        int[] prices = {7, 1, 5, 3, 6, 4};

        System.out.println("---- Best Time to Buy & Sell Stock ----");
        System.out.println("Brute  : " + maxProfitBrute(prices));
        System.out.println("Optimal: " + maxProfitOptimal(prices));
    }
}