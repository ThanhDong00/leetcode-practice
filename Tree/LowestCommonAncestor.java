public class LowestCommonAncestor {

  public static TreeNode lowestCommonAncestor(
    TreeNode root,
    TreeNode p,
    TreeNode q
  ) {
    while (true) {
      if (root.val > p.val && root.val > q.val) {
        root = root.left;
      } else if (root.val < p.val && root.val < q.val) {
        root = root.right;
      } else {
        return root;
      }
    }
  }

  private static TreeNode find(TreeNode root, int val) {
    while (true) {
      if (root.val == val) {
        return root;
      } else if (val < root.val) {
        root = root.left;
      } else {
        root = root.right;
      }
    }
  }

  private static void check(TreeNode tree, int p, int q, int expected) {
    int actual = lowestCommonAncestor(tree, find(tree, p), find(tree, q)).val;
    assert actual == expected : "LCA(" +
      p +
      ", " +
      q +
      ") = " +
      actual +
      ", expected: " +
      expected;
  }

  public static void main(String[] args) {
    TreeNode t = TreeNode.build(new Integer[] {
      6,
      2,
      8,
      0,
      4,
      7,
      9,
      null,
      null,
      3,
      5,
    });

    check(t, 2, 8, 6); // 1. hai phía của gốc
    check(t, 2, 4, 2); // 2. một node là tổ tiên của node kia
    check(t, 3, 5, 4); // 3. cùng nằm sâu trong cây con phải của node 2
    check(t, 0, 5, 2); // 4. hai phía của node 2, không phải gốc
    check(t, 7, 9, 8); // 5. cả hai ở cây con phải của gốc
    check(t, 8, 2, 6); // 6. đảo thứ tự p, q
    check(t, 3, 3, 3); // 7. p và q là cùng một node
    check(t, 6, 5, 6); // 8. gốc là một trong hai node

    TreeNode s = TreeNode.build(new Integer[] { 2, 1 });
    check(s, 2, 1, 2); // 9. cây nhỏ nhất có hai node

    TreeNode k = TreeNode.build(new Integer[] { 3, 2, null, 1 });
    check(k, 1, 2, 2); // 10. cây lệch trái

    IO.println("All Pass");
  }
}
