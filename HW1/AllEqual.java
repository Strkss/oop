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
public class AllEqual {
  /**
   * Main function.
   */
  public static void main(String[] args) {
    int a = Integer.parseInt(args[0]);
    int b = Integer.parseInt(args[1]);
    int c = Integer.parseInt(args[2]);
    if (a == b && b == c) {
      System.out.println("equal");
    } else {
      System.out.println("not equal");
    }
  }
}
