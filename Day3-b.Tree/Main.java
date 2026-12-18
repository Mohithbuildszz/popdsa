import java.util.Scanner;

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
}

public class Main {
    static TreeNode insert(TreeNode r, int v) {
        if (r == null) return new TreeNode(v);
        if (v < r.val) r.left = insert(r.left, v);
        else if (v > r.val) r.right = insert(r.right, v);
        return r;
    }

    static boolean hasPathSum(TreeNode r, int sum) {
        if (r == null) return false;
        if (r.left == null && r.right == null) return sum == r.val;
        return hasPathSum(r.left, sum - r.val) || hasPathSum(r.right, sum - r.val);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TreeNode root = null;
        while (n-- > 0) root = insert(root, sc.nextInt());
        System.out.println(hasPathSum(root, sc.nextInt()));
        sc.close();
    }
}
