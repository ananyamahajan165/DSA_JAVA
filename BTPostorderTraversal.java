
public class BTPostorderTraversal {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // 1. Postorder using Recursion
    static void postorderRecursive(Node root) {

        if (root == null) {
            return;
        }

        postorderRecursive(root.left);

        postorderRecursive(root.right);

        System.out.print(root.data + " ");
    }

    // 2. Postorder using Iterative Stack
    static void postorderIterative(Node root) {

        if (root == null) {
            return;
        }

        java.util.Deque<Node> stack1 = new java.util.ArrayDeque<>();
        java.util.Deque<Node> stack2 = new java.util.ArrayDeque<>();

        stack1.push(root);

        while (!stack1.isEmpty()) {

            Node current = stack1.pop();

            stack2.push(current);

            if (current.left != null) {
                stack1.push(current.left);
            }

            if (current.right != null) {
                stack1.push(current.right);
            }
        }

        while (!stack2.isEmpty()) {
            System.out.print(stack2.pop().data + " ");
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

        System.out.println("Postorder Recursive:");
        postorderRecursive(root);

        System.out.println();

        System.out.println("Postorder Iterative:");
        postorderIterative(root);
    }
}
