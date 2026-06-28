import java.util.*;

public class DSA_All_Solutions {


    // 1. Contains Duplicate

    public static boolean containsDuplicateBrute(int[] nums) {

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) return true;
            }
        }
        return false;
    }

    public static boolean containsDuplicateOptimal(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (set.contains(num)) return true;
            set.add(num);
        }
        return false;
    }


    // 2. Two Sum


    public static int[] twoSumBrute(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target)
                    return new int[]{i, j};
            }
        }
        return new int[]{-1, -1};
    }

    public static int[] twoSumOptimal(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int diff = target - nums[i];

            if (map.containsKey(diff)) {
                return new int[]{map.get(diff), i};
            }

            map.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }


    // 3. Maximum Number of Balloons


    public static int maxBalloonsOptimal(String text) {

        int[] freq = new int[26];

        for (char c : text.toCharArray()) {
            freq[c - 'a']++;
        }

        freq['l' - 'a'] /= 2;
        freq['o' - 'a'] /= 2;

        return Math.min(
                Math.min(freq['b' - 'a'], freq['a' - 'a']),
                Math.min(freq['l' - 'a'],
                        Math.min(freq['o' - 'a'], freq['n' - 'a']))
        );
    }


    // MAIN

    public static void main(String[] args) {

        System.out.println(containsDuplicateOptimal(new int[]{1,2,3,1}));

        System.out.println(Arrays.toString(
                twoSumOptimal(new int[]{2,7,11,15}, 9)
        ));

        System.out.println(maxBalloonsOptimal("loonbalxballpoon"));
    }
}