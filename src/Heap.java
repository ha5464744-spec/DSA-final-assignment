import java.util.*;

public class Heap {


    // 1. Last

    // Brute force
    public static int lastStoneWeightBrute(int[] stones) {

        ArrayList<Integer> list = new ArrayList<>();
        for (int s : stones) list.add(s);

        while (list.size() > 1) {

            Collections.sort(list);

            int y = list.remove(list.size() - 1);
            int x = list.remove(list.size() - 1);

            if (y != x) {
                list.add(y - x);
            }
        }

        return list.size() == 0 ? 0 : list.get(0);
    }

    // Optimal
    public static int lastStoneWeightOptimal(int[] stones) {

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        for (int s : stones) maxHeap.add(s);

        while (maxHeap.size() > 1) {

            int y = maxHeap.poll();
            int x = maxHeap.poll();

            if (y != x) {
                maxHeap.add(y - x);
            }
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }


    // 2. largest element


    // Brute force
    public static int kthLargestBrute(int[] nums, int k) {

        Arrays.sort(nums);
        return nums[nums.length - k];
    }

    // Optimal
    public static int kthLargestOptimal(int[] nums, int k) {

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {

            minHeap.add(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }


    // 3. top

    // Brute force
    public static int[] topKFrequentBrute(int[] nums, int k) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        List<Integer> list = new ArrayList<>(freq.keySet());

        list.sort((a, b) -> freq.get(b) - freq.get(a));

        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = list.get(i);
        }

        return result;
    }

    // Optimal
    public static int[] topKFrequentOptimal(int[] nums, int k) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> minHeap =
                new PriorityQueue<>((a, b) -> freq.get(a) - freq.get(b));

        for (int num : freq.keySet()) {

            minHeap.add(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[] result = new int[k];

        for (int i = k - 1; i >= 0; i--) {
            result[i] = minHeap.poll();
        }

        return result;
    }
    public static void main(String[] args) {

        int[] stones = {2, 7, 4, 1, 8, 1};

        System.out.println("Last  (Brute): "
                + lastStoneWeightBrute(stones.clone()));

        System.out.println("Last  (Optimal): "
                + lastStoneWeightOptimal(stones.clone()));

        int[] nums = {3, 2, 1, 5, 6, 4};

        System.out.println(" Largest (Brute): "
                + kthLargestBrute(nums.clone(), 2));

        System.out.println(" Largest (Optimal): "
                + kthLargestOptimal(nums.clone(), 2));

        int[] arr = {1, 1, 1, 2, 2, 3};

        System.out.println("Top (Brute): "
                + Arrays.toString(topKFrequentBrute(arr, 2)));

        System.out.println("Top  (Optimal): "
                + Arrays.toString(topKFrequentOptimal(arr, 2)));
    }
}
