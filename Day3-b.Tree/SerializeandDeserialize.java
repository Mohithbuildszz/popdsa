
import java.util.*;

public class SerializeandDeserialize {

    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int x) {
            val = x;
        }
    }

    // Construct Binary Tree from Level Order Input
    public static TreeNode buildTree(String[] arr) {

        if (arr.length == 0 || arr[0].equalsIgnoreCase("null")) {
            return null;
        }

        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        int i = 1;

        while (!q.isEmpty() && i < arr.length) {

            TreeNode current = q.poll();

            // Left Child
            if (i < arr.length && !arr[i].equalsIgnoreCase("null")) {
                current.left = new TreeNode(Integer.parseInt(arr[i]));
                q.add(current.left);
            }
            i++;

            // Right Child
            if (i < arr.length && !arr[i].equalsIgnoreCase("null")) {
                current.right = new TreeNode(Integer.parseInt(arr[i]));
                q.add(current.right);
            }
            i++;
        }

        return root;
    }

    // Serialization: Tree -> String
    public static String serialize(TreeNode root) {

        if (root == null) {
            return "";
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        StringBuilder result = new StringBuilder();

        while (!q.isEmpty()) {

            TreeNode temp = q.poll();

            if (temp == null) {
                result.append("# ");
                continue;
            }

            result.append(temp.val).append(" ");

            q.add(temp.left);
            q.add(temp.right);
        }

        return result.toString().trim();
    }

    // Deserialization: String -> Tree
    public static TreeNode deserialize(String data) {

        if (data == null || data.isEmpty()) {
            return null;
        }

        String[] arr = data.split(" ");

        TreeNode root = new TreeNode(Integer.parseInt(arr[0]));

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        int i = 1;

        while (!q.isEmpty() && i < arr.length) {

            TreeNode current = q.poll();

            // Left Child
            if (!arr[i].equals("#")) {
                current.left = new TreeNode(Integer.parseInt(arr[i]));
                q.add(current.left);
            }
            i++;

            // Right Child
            if (i < arr.length && !arr[i].equals("#")) {
                current.right = new TreeNode(Integer.parseInt(arr[i]));
                q.add(current.right);
            }
            i++;
        }

        return root;
    }

    // Print Tree in Level Order
    public static void printTree(TreeNode root) {

        if (root == null) {
            System.out.println("Empty Tree");
            return;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while (!q.isEmpty()) {

            TreeNode temp = q.poll();

            if (temp == null) {
                continue;
            }

            System.out.print(temp.val + " ");

            q.add(temp.left);
            q.add(temp.right);
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // User Input
        System.out.println("Enter Binary Tree in Level Order:");
        System.out.println("Use null for missing nodes");

        String input = sc.nextLine();

        String[] arr = input.trim().split("\\s+");

        // Construct Original Tree
        TreeNode root = buildTree(arr);

        System.out.println("\nOriginal Tree:");
        printTree(root);

        // Serialize
        String encoded = serialize(root);

        System.out.println("\nSerialized String:");
        System.out.println(encoded);

        // Deserialize
        TreeNode decoded = deserialize(encoded);

        System.out.println("\nDeserialized Tree:");
        printTree(decoded);

        sc.close();
    }
}
