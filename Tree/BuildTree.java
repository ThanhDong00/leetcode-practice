import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BuildTree {

  private static int preIndex;
  private static Map<Integer, Integer> inIndex;

  public static TreeNode buildTree(int[] preorder, int[] inorder) {
    preIndex = 0;
    inIndex = new HashMap<>();

    for (int i = 0; i < inorder.length; i++) {
      inIndex.put(inorder[i], i);
    }

    return build(preorder, 0, inorder.length - 1);
  }

  private static TreeNode build(int[] preorder, int inStart, int inEnd) {
    if (inStart > inEnd) return null;

    int rootVal = preorder[preIndex++];
    TreeNode root = new TreeNode(rootVal);

    int mid = inIndex.get(rootVal);

    root.left = build(preorder, inStart, mid - 1);
    root.right = build(preorder, mid + 1, inEnd);

    return root;
  }

  private static void preorder(TreeNode node, List<Integer> out) {
    if (node == null) return;
    out.add(node.val);
    preorder(node.left, out);
    preorder(node.right, out);
  }

  private static void inorder(TreeNode node, List<Integer> out) {
    if (node == null) return;
    inorder(node.left, out);
    out.add(node.val);
    inorder(node.right, out);
  }

  // check by compare Tree after build with preOrder and inOrder input
  private static void check(String name, int[] pre, int[] in) {
    TreeNode root = buildTree(pre, in);

    List<Integer> gotPre = new ArrayList<>();
    List<Integer> gotIn = new ArrayList<>();
    preorder(root, gotPre);
    inorder(root, gotIn);

    List<Integer> expPre = Arrays.stream(pre).boxed().toList();
    List<Integer> expIn = Arrays.stream(in).boxed().toList();

    if (!gotPre.equals(expPre) || !gotIn.equals(expIn)) {
      throw new AssertionError(
        "FAIL [" +
          name +
          "] preorder=" +
          Arrays.toString(pre) +
          " inorder=" +
          Arrays.toString(in) +
          " -> rebuilt preorder=" +
          gotPre +
          ", inorder=" +
          gotIn
      );
    }
    IO.println("PASS [" + name + "]");
  }

  public static void main(String[] args) {
    check(
      "example 1",
      new int[] { 3, 9, 20, 15, 7 },
      new int[] { 9, 3, 15, 20, 7 }
    );
    check("single node", new int[] { 1 }, new int[] { 1 });
    check("empty tree", new int[] {}, new int[] {});
    check("only left children", new int[] { 3, 2, 1 }, new int[] { 1, 2, 3 });
    check("only right children", new int[] { 1, 2, 3 }, new int[] { 1, 2, 3 });
    check("two nodes, left child", new int[] { 2, 1 }, new int[] { 1, 2 });
    check("two nodes, right child", new int[] { 1, 2 }, new int[] { 1, 2 });
    check(
      "perfect tree",
      new int[] { 4, 2, 1, 3, 6, 5, 7 },
      new int[] { 1, 2, 3, 4, 5, 6, 7 }
    );
    check("zigzag", new int[] { 1, 2, 3, 4 }, new int[] { 2, 4, 3, 1 });
    check(
      "negative values",
      new int[] { -1, -2, -3 },
      new int[] { -2, -1, -3 }
    );

    IO.println("All tests passed");
  }
}
