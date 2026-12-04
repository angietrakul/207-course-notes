/** Class Rectangle. */
public class Rectangle {
  private double width;
  private double height;

  /** Rectangle creator. */
  public Rectangle(double w, double h) {

    this.width = w;
    this.height = h;
  }

  /** Calculates the rectangle's area. */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by a factor.
   *
   * @param factor is the factor.
   */
  public void scale(double factor) {

    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares the size of two rectangles.
   *
   * @param other is the other rectangle.
   * @return True if the rectangle is bigger than the other rectangle.
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
