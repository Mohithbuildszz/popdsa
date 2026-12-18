
import java.util.*;

public class inorder {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // Level Order Insertion
    static Node insert(Node root, int data) {

        Node newnode = new Node(data);

        if (root == null) {
            return newnode;
        }

        Queue<Node> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            Node current = q.poll();

            if (current.left == null) {
                current.left = newnode;
                return root;
            } else {
                q.add(current.left);
            }

            if (current.right == null) {
                current.right = newnode;
                return root;
            } else {
                q.add(current.right);
            }
        }

        return root;
    }

    // Inorder Traversal
    static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    // Height of Binary Tree (in edges)
    static int height(Node root) {

        if (root == null) {
            return -1;
        }

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return 1 + Math.max(leftHeight, rightHeight);
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(6);
        root.right = new Node(9);

        root.left.left = new Node(0);
        root.left.right = new Node(12);

        root = insert(root, 15);

        System.out.print("Inorder: ");
        inorder(root);

        System.out.println();

        System.out.println("Height: " + height(root));
    }
}
