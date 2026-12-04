public class ValidBST {

  public static boolean isValidBST(TreeNode root) {
    return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
  }

  private static boolean isValid(TreeNode node, long min, long max) {
    if (node == null) return true;
    if (node.val <= min || node.val >= max) return false;

    return (
      isValid(node.left, min, node.val) && isValid(node.right, node.val, max)
    );
  }

  private static void check(String name, Integer[] input, boolean expected) {
    boolean actual = isValidBST(TreeNode.build(input));
    if (actual != expected) {
      throw new AssertionError(
        "FAIL [" +
          name +
          "] input=" +
          java.util.Arrays.toString(input) +
          " -> got " +
          actual +
          ", expected " +
          expected
      );
    }
    IO.println("PASS [" + name + "]");
  }

  public static void main(String[] args) {
    check("example 1", new Integer[] { 2, 1, 3 }, true);
    check("example 2", new Integer[] { 5, 1, 4, null, null, 3, 6 }, false);
    check("empty tree", new Integer[] {}, true);
    check("single node", new Integer[] { 1 }, true);
    check("duplicate (left child)", new Integer[] { 1, 1 }, false);
    check("duplicate (right child)", new Integer[] { 1, null, 1 }, false);
    check(
      "valid only against direct children",
      new Integer[] { 5, 4, 6, null, null, 3, 7 },
      false
    );
    check(
      "left grandchild greater than root",
      new Integer[] { 10, 5, 15, null, null, 6, 20 },
      false
    );
    check(
      "right grandchild smaller than root",
      new Integer[] { 10, 5, 15, 1, 12 },
      false
    );
    check("valid left-skewed tree", new Integer[] { 3, 2, null, 1 }, true);
    check(
      "valid right-skewed tree",
      new Integer[] { 1, null, 2, null, 3 },
      true
    );
    check("valid perfect tree", new Integer[] { 4, 2, 6, 1, 3, 5, 7 }, true);
    check("valid negative values", new Integer[] { -1, -2, 0 }, true);
    check("MIN_VALUE single node", new Integer[] { Integer.MIN_VALUE }, true);
    check("MAX_VALUE single node", new Integer[] { Integer.MAX_VALUE }, true);
    check(
      "MIN_VALUE as left child",
      new Integer[] { 0, Integer.MIN_VALUE },
      true
    );
    check(
      "MAX_VALUE as right child",
      new Integer[] { 0, null, Integer.MAX_VALUE },
      true
    );

    IO.println("All tests passed");
  }
}
