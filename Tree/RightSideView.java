import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class RightSideView {

  public static List<Integer> rightSideView(TreeNode root) {
    List<Integer> result = new ArrayList<>();

    if (root == null) return result;

    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.add(root);

    while (!queue.isEmpty()) {
      int size = queue.size();

      for (int i = 0; i < size; i++) {
        TreeNode node = queue.poll();

        if (i == size - 1) {
          result.add(node.val);
        }
        if (node.left != null) {
          queue.add(node.left);
        }
        if (node.right != null) {
          queue.add(node.right);
        }
      }
    }
    return result;
  }

  private static void check(Integer[] input, List<Integer> expected) {
    TreeNode tree = TreeNode.build(input);
    List<Integer> actual = rightSideView(tree);
    assert actual.equals(expected) : "Get " + actual + ", expected " + expected;
  }

  public static void main(String[] args) {
    // 1. Ví dụ đề bài
    check(new Integer[] { 1, 2, 3, null, 5, null, 4 }, List.of(1, 3, 4));

    // 2. Ví dụ đề bài: có node sâu bên trái nhìn thấy được
    check(
      new Integer[] { 1, 2, 3, 4, null, null, null, 5 },
      List.of(1, 3, 4, 5)
    );

    // 3. Chỉ có con phải
    check(new Integer[] { 1, null, 3 }, List.of(1, 3));

    // 4. Cây rỗng
    check(new Integer[] {}, List.of());

    // 5. Một node
    check(new Integer[] { 1 }, List.of(1));

    // 6. Lệch trái hoàn toàn (mọi node đều nhìn thấy)
    check(new Integer[] { 1, 2, null, 3, null, 4 }, List.of(1, 2, 3, 4));

    // 7. Lệch phải hoàn toàn
    check(new Integer[] { 1, null, 2, null, 3 }, List.of(1, 2, 3));

    // 8. Cây đầy đủ (perfect)
    check(new Integer[] { 1, 2, 3, 4, 5, 6, 7 }, List.of(1, 3, 7));

    // 9. Cây con phải ngắn hơn cây con trái (phải "nhìn xuyên" sang trái)
    check(new Integer[] { 1, 2, 3, 4, 5 }, List.of(1, 3, 5));

    // 10. Giá trị âm và trùng nhau
    check(new Integer[] { -1, -1, -1 }, List.of(-1, -1));
  }
}
