
public class BTpathSum {

    public static class Node {
        public int data;
        public Node left, right;

        public Node(int data) {
            this.data = data;
        }
    }

    public static boolean hasPathSum(Node root, int targetSum) {
        return hasPathSum(root, (long) targetSum);
    }

    private static boolean hasPathSum(Node root, long remainingSum) {
        if (root == null) {
            return false;
        }

        remainingSum -= root.data;

        if (root.left == null && root.right == null) {
            return remainingSum == 0;
        }

        return hasPathSum(root.left, remainingSum)
                || hasPathSum(root.right, remainingSum);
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

        System.out.println("Has path sum " + targetSum + ": " + hasPathSum(root, targetSum));
        System.out.println("Has path sum 23: " + hasPathSum(root, 23));
        System.out.println("Has path sum 0: " + hasPathSum(root, 0));
    }
}
