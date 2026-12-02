/**
 * Exercise (Chapter 2: Classes) — overloading, constructors, and static methods.
 *
 * "Overloading" means having several methods (or constructors) with the same
 * name that differ in their parameters. Complete the bodies below so the three
 * `hash` methods and the two constructors behave as documented, then run
 * MyHashingTest. Edit only this file.
 *
 * Relevant reading: 2.4. Constructors, 2.5. Overloading methods, 2.7. Static
 * methods.
 */
public class MyHashing {

  /** The seed carried by this object; updated by the instance hash methods. */
  private int seed;

  /** A shared constant used by the char-based hash. */
  public static final int MODULO = 42;

  /** Creates a MyHashing whose seed starts at 0. */
  public MyHashing() {
    // The instance field seed defaults to 0.
  }

  public MyHashing(int seed) {
    this.seed = seed;
  }

  public int hash(int value) {
    int previousSeed = seed;
    seed = value;
    return previousSeed;
  }

  public int hash(char value) {
    int previousSeed = seed;
    seed = value;
    return (previousSeed + value) % MODULO;
  }

  public static int hash(String value) {
    int sum = 0;
    for (char character : value.toCharArray()) {
      sum += character;
    }
    return sum;
  }
}
