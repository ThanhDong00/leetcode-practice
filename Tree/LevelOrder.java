import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class LevelOrder {

  public static List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();

    if (root == null) {
      return result;
    }

    Queue<TreeNode> queue = new ArrayDeque<>();
    queue.add(root);

    while (!queue.isEmpty()) {
      int len = queue.size();
      List<Integer> level = new ArrayList<>();

      for (int i = 0; i < len; i++) {
        TreeNode node = queue.poll();
        level.add(node.val);

        if (node.left != null) {
          queue.add(node.left);
        }

        if (node.right != null) {
          queue.add(node.right);
        }
      }

      result.add(level);
    }

    return result;
  }

  private static void check(Integer[] input, List<List<Integer>> expected) {
    TreeNode tree = TreeNode.build(input);
    List<List<Integer>> actual = levelOrder(tree);
    assert actual.equals(expected) : "Get " + actual + ", expected " + expected;
  }

  public static void main(String[] args) {
    // 1. Ví dụ đề bài
    check(
      new Integer[] { 3, 9, 20, null, null, 15, 7 },
      List.of(List.of(3), List.of(9, 20), List.of(15, 7))
    );

    // 2. Một node
    check(new Integer[] { 1 }, List.of(List.of(1)));

    // 3. Cây rỗng
    check(new Integer[] {}, List.of());

    // 4. Cây đầy đủ (perfect)
    check(
      new Integer[] { 1, 2, 3, 4, 5, 6, 7 },
      List.of(List.of(1), List.of(2, 3), List.of(4, 5, 6, 7))
    );

    // 5. Lệch trái hoàn toàn
    check(
      new Integer[] { 1, 2, null, 3 },
      List.of(List.of(1), List.of(2), List.of(3))
    );

    // 6. Lệch phải hoàn toàn
    check(
      new Integer[] { 1, null, 2, null, 3 },
      List.of(List.of(1), List.of(2), List.of(3))
    );

    // 7. Chỉ có con phải ở tầng 1, rồi mở rộng
    check(
      new Integer[] { 1, null, 2, 3, 4 },
      List.of(List.of(1), List.of(2), List.of(3, 4))
    );

    // 8. Có "lỗ" ở giữa tầng (thứ tự trái sang phải phải đúng)
    check(
      new Integer[] { 1, 2, 3, 4, null, null, 5 },
      List.of(List.of(1), List.of(2, 3), List.of(4, 5))
    );

    // 9. Giá trị âm và trùng nhau
    check(new Integer[] { -1, -1, -1 }, List.of(List.of(-1), List.of(-1, -1)));
  }
}
