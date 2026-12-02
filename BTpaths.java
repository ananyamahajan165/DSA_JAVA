
import java.util.*;

public class BTpaths {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            left = null;
            right = null;
        }
    }

    static List<String> binaryTreePaths(Node root) {

        List<String> ans = new ArrayList<>();

        if (root == null) {
            return ans;
        }

        findPaths(root, "", ans);

        return ans;
    }

    static void findPaths(Node root, String path, List<String> ans) {

        if (root == null) {
            return;
        }

        // Add current node to path
        if (path.length() == 0) {
            path = path + root.data;
        } else {
            path = path + "->" + root.data;
        }

        // Check if current node is a leaf
        if (root.left == null && root.right == null) {
            ans.add(path);
            return;
        }

        // Explore left subtree
        findPaths(root.left, path, ans);

        // Explore right subtree
        findPaths(root.right, path, ans);
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(2);
        root.right = new Node(3);

        root.left.right = new Node(5);

        System.out.println(binaryTreePaths(root));
    }
}
