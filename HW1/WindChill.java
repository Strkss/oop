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
public class WindChill {
  /**
   * Main function.
   */
  public static void main(String[] args) {
    double t = Double.parseDouble(args[0]);
    double v = Double.parseDouble(args[1]);
    System.out.println(35.74 + 0.6215 * t + (0.4275 * t - 35.75) * Math.pow(v, 0.16));
  }
}
