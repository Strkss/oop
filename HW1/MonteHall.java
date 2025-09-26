import java.util.Random;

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
public class MonteHall {
  /**
   * Main function.
   */
  public static void main(String[] args) {
    int n = Integer.parseInt(args[0]);
    int switchWon = 0;
    int keepWon = 0;
    for (int i = 0; i < n; i++) {
      double seed = Math.random();
      boolean inCarDoor = seed <= 1.0 / 3.0;
      if (inCarDoor) {
        keepWon++;
      } else {
        switchWon++;
      }
    }
    System.out.println("Switch Door Success Rate: " + Math.round(switchWon * 1.0 / n * 100)
        + "\nKeep Door Success Rate: " + Math.round(keepWon * 1.0 / n * 100));
  }
}
