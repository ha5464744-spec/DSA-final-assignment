import java.util.*;

public class Bst {

    static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // 1. Invert Binary Tree


    // Brute/Optimal
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;

        TreeNode temp = root.left;
        root.left = invertTree(root.right);
        root.right = invertTree(temp);

        return root;
    }


    // 2. Maximum Depth of Binary Tree


    // Brute
    public int maxDepthBrute(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int depth = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            depth++;

            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                if (node.left != null) q.add(node.left);
                if (node.right != null) q.add(node.right);
            }
        }
        return depth;
    }

    // Optimal
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }


    // 3. Kth Smallest Element in BST


    // Brute
    public int kthSmallestBrute(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        inorder(root, list);
        return list.get(k - 1);
    }

    private void inorder(TreeNode root, List<Integer> list) {
        if (root == null) return;
        inorder(root.left, list);
        list.add(root.val);
        inorder(root.right, list);
    }

    // Optimal
    int count = 0;
    int result = -1;

    public int kthSmallest(TreeNode root, int k) {
        count = 0;
        result = -1;
        inorderK(root, k);
        return result;
    }

    private void inorderK(TreeNode root, int k) {
        if (root == null) return;

        inorderK(root.left, k);

        count++;
        if (count == k) {
            result = root.val;
            return;
        }

        inorderK(root.right, k);
    }


    // 4. Diameter of Binary Tree


    // Brute
    public int diameterOfBinaryTreeBrute(TreeNode root) {
        if (root == null) return 0;

        int d1 = height(root.left) + height(root.right);
        int d2 = diameterOfBinaryTreeBrute(root.left);
        int d3 = diameterOfBinaryTreeBrute(root.right);

        return Math.max(d1, Math.max(d2, d3));
    }

    private int height(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    // Optimal
    int diameter = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        heightOpt(root);
        return diameter;
    }

    private int heightOpt(TreeNode root) {
        if (root == null) return 0;

        int lh = heightOpt(root.left);
        int rh = heightOpt(root.right);

        diameter = Math.max(diameter, lh + rh);

        return 1 + Math.max(lh, rh);
    }


    // 5. Validate Binary Search Tree


    // Brute
    public boolean isValidBSTBrute(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inorder(root, list);

        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) <= list.get(i - 1)) return false;
        }
        return true;
    }

    // Optimal
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {
        if (node == null) return true;

        if (node.val <= min || node.val >= max) return false;

        return validate(node.left, min, node.val)
                && validate(node.right, node.val, max);
    }

    // 6. Trie


    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    class Trie {
        TrieNode root = new TrieNode();

        public void insert(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (node.children[idx] == null) {
                    node.children[idx] = new TrieNode();
                }
                node = node.children[idx];
            }
            node.isEnd = true;
        }

        public boolean search(String word) {
            TrieNode node = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (node.children[idx] == null) return false;
                node = node.children[idx];
            }
            return node.isEnd;
        }

        public boolean startsWith(String prefix) {
            TrieNode node = root;
            for (char c : prefix.toCharArray()) {
                int idx = c - 'a';
                if (node.children[idx] == null) return false;
                node = node.children[idx];
            }
            return true;
        }
    }


    // 7. Minimum


    // Brute
    public int getMinimumDifferenceBrute(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inorder(root, list);

        int min = Integer.MAX_VALUE;
        for (int i = 1; i < list.size(); i++) {
            min = Math.min(min, list.get(i) - list.get(i - 1));
        }
        return min;
    }

    // Optimal
    int prev = -1;
    int minDiff = Integer.MAX_VALUE;

    public int getMinimumDifference(TreeNode root) {
        prev = -1;
        minDiff = Integer.MAX_VALUE;
        inorderDiff(root);
        return minDiff;
    }

    private void inorderDiff(TreeNode root) {
        if (root == null) return;

        inorderDiff(root.left);

        if (prev != -1) {
            minDiff = Math.min(minDiff, root.val - prev);
        }
        prev = root.val;

        inorderDiff(root.right);
    }
}