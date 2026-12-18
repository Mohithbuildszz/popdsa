
import java.util.*;

public class display{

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

    // Insert a new node using Queue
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

    // Display Binary Tree using Queue
    static void display(Node root) {

        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }

        Queue<Node> q = new LinkedList<>();

        q.add(root);

        while (!q.isEmpty()) {

            Node current = q.poll();

            System.out.print(current.data + " ");

            if (current.left != null) {
                q.add(current.left);
            }

            if (current.right != null) {
                q.add(current.right);
            }
        }
    }

    public static void main(String[] args) {

        Node root = new Node(1);

        root.left = new Node(6);
        root.right = new Node(9);

        root.left.left = new Node(0);
        root.left.right = new Node(12);

        // Insert new nodes
        root = insert(root, 15);
        root = insert(root, 20);

        // Display Binary Tree
        System.out.println("Level Order Traversal:");

        display(root);
    }
}
