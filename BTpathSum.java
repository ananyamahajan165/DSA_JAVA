
public class BTpathSum {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    static boolean hasPathSum(Node root, int targetSum) {

        // Base case
        if (root == null) {
            return false;
        }

        // Subtract current node value
        targetSum = targetSum - root.data;

        // Check leaf node
        if (root.left == null && root.right == null) {
            return targetSum == 0;
        }

        // Search left or right subtree
        return hasPathSum(root.left, targetSum) ||
               hasPathSum(root.right, targetSum);
    }

    public static void main(String[] args) {

        Node root = new Node(5);

        root.left = new Node(4);
        root.right = new Node(8);

        root.left.left = new Node(11);

        root.left.left.left = new Node(7);
        root.left.left.right = new Node(2);

        root.right.left = new Node(13);
        root.right.right = new Node(4);

        root.right.right.right = new Node(1);

        int targetSum = 22;

        System.out.println(hasPathSum(root, targetSum));
    }
}
