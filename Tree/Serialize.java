import java.util.ArrayList;
import java.util.List;

public class Serialize {

  public static String serialize(TreeNode root) {
    List<String> result = new ArrayList<>();
    preorder(root, result);
    return String.join(",", result);
  }

  private static void preorder(TreeNode root, List<String> result) {
    if (root == null) {
      result.add("null");
      return;
    }

    result.add(String.valueOf(root.val));
    preorder(root.left, result);
    preorder(root.right, result);
  }

  public static void main(String[] args) {
    TreeNode tree = TreeNode.build(new Integer[] { 1, 2, 3, null, 5, null, 4 });
    TreeNode.printTree(tree);
    IO.println(serialize(tree));
  }
}
