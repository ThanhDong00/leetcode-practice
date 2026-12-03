public class GoodNode {

  public static int goodNodes(TreeNode root) {
    return dfs(root, Integer.MIN_VALUE);
  }

  public static int dfs(TreeNode root, Integer max) {
    if (root == null) return 0;

    int count = root.val >= max ? 1 : 0;
    int newMax = Math.max(max, root.val);

    count += dfs(root.left, newMax);
    count += dfs(root.right, newMax);

    return count;
  }

  private static int failed = 0;

  private static void check(String name, Integer[] input, int expected) {
    int actual = goodNodes(TreeNode.build(input));
    if (actual != expected) {
      failed++;
      IO.println(
        "FAIL [" +
          name +
          "] input=" +
          java.util.Arrays.toString(input) +
          " -> get " +
          actual +
          ", expected " +
          expected
      );
    } else {
      IO.println("PASS [" + name + "]");
    }
  }

  public static void main(String[] args) {
    check("de bai 1", new Integer[] { 3, 1, 4, 3, null, 1, 5 }, 4);
    check("de bai 2", new Integer[] { 3, 3, null, 4, 2 }, 3);
    check("mot node", new Integer[] { 1 }, 1);
    check("cay rong", new Integer[] {}, 0);
    check("giam dan", new Integer[] { 5, 4, null, 3, null, 2 }, 1);
    check("tang dan", new Integer[] { 1, null, 2, null, 3, null, 4 }, 4);
    check("bang nhau", new Integer[] { 2, 2, 2 }, 3);
    check("toan so am", new Integer[] { -1, -2, -3 }, 1);
    check("so am tang dan", new Integer[] { -5, -3, -1 }, 3);
    check("hai nhanh doc lap", new Integer[] { 5, 9, 4, null, null, 4, 6 }, 3);
    check(
      "gia tri MIN_VALUE",
      new Integer[] { Integer.MIN_VALUE, Integer.MIN_VALUE },
      2
    );

    IO.println("\nTotal FAILED: " + failed);
  }
}
