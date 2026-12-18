import java.util.Scanner;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}

class Solution {
    private int minimum(TreeNode root) {
        while (root.left != null) {
            root = root.left;
        }
        return root.val;
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            } else {
                int mini = minimum(root.right);
                root.val = mini;
                root.right = deleteNode(root.right, mini);
            }
        }
        return root;
    }
}

public class deletion {
    private static TreeNode insert(TreeNode root, int val) {
        if (root == null) {
            return new TreeNode(val);
        }
        if (val < root.val) {
            root.left = insert(root.left, val);
        } else if (val > root.val) {
            root.right = insert(root.right, val);
        }
        return root;
    }

    private static void inorder(TreeNode root) {
        if (root == null) {
            return;
        }
        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Solution sol = new Solution();

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        TreeNode root = null;
        System.out.print("Enter " + n + " node values: ");
        for (int i = 0; i < n; i++) {
            root = insert(root, sc.nextInt());
        }

        System.out.print("Inorder before deletion: ");
        inorder(root);
        System.out.println();

        System.out.print("Enter key to delete: ");
        int key = sc.nextInt();

        root = sol.deleteNode(root, key);

        System.out.print("Inorder after deletion: ");
        inorder(root);
        System.out.println();

        sc.close();
    }
}
