
public class BTPreorderTraversal {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // 1. Preorder using Recursion
    static void preorderRecursive(Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");

        preorderRecursive(root.left);

        preorderRecursive(root.right);
    }

    // 2. Preorder using Iterative Stack
    static void preorderIterative(Node root) {

        if (root == null) {
            return;
        }

        java.util.Deque<Node> stack = new java.util.ArrayDeque<>();

        stack.push(root);

        while (!stack.isEmpty()) {

            Node current = stack.pop();

            System.out.print(current.data + " ");

            // Push right first
            if (current.right != null) {
                stack.push(current.right);
            }

            // Push left second
            if (current.left != null) {
                stack.push(current.left);
            }
        }
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        System.out.println("Preorder Recursive:");
        preorderRecursive(root);

        System.out.println();

        System.out.println("Preorder Iterative:");
        preorderIterative(root);
    }
}
