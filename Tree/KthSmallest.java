import java.util.ArrayList;
import java.util.List;

public class KthSmallest {

  public static Integer kthSmallest(TreeNode root, int k) {
    List<Integer> result = new ArrayList<>();
    inorder(root, result);

    return result.get(k - 1);
  }

  private static void inorder(TreeNode root, List<Integer> result) {
    if (root == null) return;

    inorder(root.left, result);
    result.add(root.val);
    inorder(root.right, result);
  }

  private static void check(
    String name,
    Integer[] input,
    int k,
    Integer expected
  ) {
    Integer actual = KthSmallest.kthSmallest(TreeNode.build(input), k);

    if (!java.util.Objects.equals(actual, expected)) {
      throw new AssertionError(
        "FAIL [" +
          name +
          "] input=" +
          java.util.Arrays.toString(input) +
          ", k=" +
          k +
          " -> got " +
          actual +
          ", expected " +
          expected
      );
    }

    IO.println("PASS [" + name + "]");
  }

  public static void main(String[] args) {
    check(
      "example 1 - smallest element",
      new Integer[] { 3, 1, 4, null, 2 },
      1,
      1
    );

    check(
      "example 2 - kth smallest",
      new Integer[] { 5, 3, 6, 2, 4, null, null, 1 },
      3,
      3
    );

    check("single node - k=1", new Integer[] { 5 }, 1, 5);

    check("two nodes - smallest", new Integer[] { 2, 1 }, 1, 1);

    check("two nodes - largest", new Integer[] { 2, 1 }, 2, 2);

    check("k=1 - first element", new Integer[] { 5, 3, 7, 2, 4, 6, 8 }, 1, 2);

    check("k=n - last element", new Integer[] { 5, 3, 7, 2, 4, 6, 8 }, 7, 8);

    check("k=middle element", new Integer[] { 5, 3, 7, 2, 4, 6, 8 }, 4, 5);

    check("left-skewed tree", new Integer[] { 5, 4, null, 3, null, 2 }, 2, 3);

    check(
      "right-skewed tree",
      new Integer[] { 1, null, 2, null, 3, null, 4 },
      3,
      3
    );

    check("perfect balanced tree", new Integer[] { 4, 2, 6, 1, 3, 5, 7 }, 5, 5);

    check(
      "unbalanced tree",
      new Integer[] { 10, 5, 15, 2, 7, null, 20, 1 },
      4,
      7
    );

    check(
      "all negative values",
      new Integer[] { -3, -5, -1, -7, -4, -2, 0 },
      1,
      -7
    );

    check(
      "negative and positive values",
      new Integer[] { 0, -10, 10, -20, -5, 5, 20 },
      4,
      0
    );

    check(
      "MIN_VALUE as smallest",
      new Integer[] { 0, Integer.MIN_VALUE, 10 },
      1,
      Integer.MIN_VALUE
    );

    check(
      "MAX_VALUE as largest",
      new Integer[] { 0, -10, Integer.MAX_VALUE },
      3,
      Integer.MAX_VALUE
    );

    check(
      "MIN_VALUE and MAX_VALUE",
      new Integer[] { 0, Integer.MIN_VALUE, Integer.MAX_VALUE },
      2,
      0
    );

    TreeNode root = TreeNode.build(new Integer[] { 5, 3, 7, 2, 4, 6, 8 });

    if (!java.util.Objects.equals(KthSmallest.kthSmallest(root, 1), 2)) {
      throw new AssertionError("FAIL [repeated call - k=1]");
    }

    if (!java.util.Objects.equals(KthSmallest.kthSmallest(root, 5), 6)) {
      throw new AssertionError("FAIL [repeated call - k=5]");
    }

    if (!java.util.Objects.equals(KthSmallest.kthSmallest(root, 7), 8)) {
      throw new AssertionError("FAIL [repeated call - k=7]");
    }

    IO.println("PASS [repeated calls - state reset]");

    IO.println("All tests passed");
  }
}
