
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BTrightView {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    // Approach 1: Level Order Traversal (BFS)
    static ArrayList<Integer> rightViewBFS(Node root) {

        ArrayList<Integer> ans = new ArrayList<>();

        if (root == null) {
            return ans;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                Node current = q.poll();

                // Last node of every level
                if (i == size - 1) {
                    ans.add(current.data);
                }

                if (current.left != null) {
                    q.add(current.left);
                }

                if (current.right != null) {
                    q.add(current.right);
                }
            }
        }

        return ans;
    }

    // Approach 2: Recursion (DFS)
    static void rightViewRecursive(Node root, int level,
                                   ArrayList<Integer> ans) {

        if (root == null) {
            return;
        }

        // First node encountered at this level
        if (level == ans.size()) {
            ans.add(root.data);
        }

        // Visit right first
        rightViewRecursive(root.right, level + 1, ans);

        rightViewRecursive(root.left, level + 1, ans);
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.left = new Node(4);
        root.left.right = new Node(5);

        root.right.left = new Node(6);
        root.right.right = new Node(7);

        System.out.println("Right View using BFS:");
        System.out.println(rightViewBFS(root));

        ArrayList<Integer> ans = new ArrayList<>();

        rightViewRecursive(root, 0, ans);

        System.out.println("Right View using Recursion:");
        System.out.println(ans);
    }
}
