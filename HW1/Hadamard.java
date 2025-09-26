/**
 * Tips:
 * int? long?
 * don't submit wrong answer,
 * figure out logic first, then start writing please,
 * know about the range,
 * check if you have to input t or not,
 * modulo of negative numbers is not a%b, it is a%b + abs(b).
 *
 * <p>Stuff you should look for:
 * int overflow, array bounds,
 * special cases (n=1?),
 * do smth instead of nothing and stay organised,
 * WRITE STUFF DOWN,
 * DON'T GET STUCK ON ONE APPROACH.
 * </p>
 */
public class Hadamard {
  /**
   * Copy a matrix to a region of a larger matrix. Smaller Matrix can be inverted.
   */
  public static void copyMatrix(boolean[][] small, boolean[][] large,
                                int startRow, int startColumn, boolean isInverted) {
    int k = startRow;
    int t = startColumn;
    for (int i = 0; i < small.length; i++, k++) {
      for (int j = 0; j < small[i].length; j++, t++) {
        if (j == 0) {
          t = startColumn;
        }
        large[k][t] = isInverted ? !small[i][j] : small[i][j];
      }
    }
  }

  /**
   * Construct Hadamard Matrix recursively.
   */
  public static boolean[][] constructMatrix(int k) {
    if (k == 1) {
      boolean[][] mat = new boolean[1][1];
      mat[0][0] = true;
      return mat;
    }
    boolean[][] mat = new boolean[k][k];
    boolean[][] subMat = constructMatrix(k / 2);
    copyMatrix(subMat, mat, 0, 0, false);
    copyMatrix(subMat, mat, 0, k / 2, false);
    copyMatrix(subMat, mat, k / 2, 0, false);
    copyMatrix(subMat, mat, k / 2, k / 2, true);
    return mat;
  }

  /**
   * Main function.
   */
  public static void main(String[] args) {
    int n = Integer.parseInt(args[0]);
    boolean[][] mat = constructMatrix(n);
    for (int i = 0; i < mat.length; i++) {
      for (int j = 0; j < mat[i].length; j++) {
        System.out.print((mat[i][j] ? 1 : 0) + " ");
      }
      System.out.println();
    }
  }
}
