/**
 * Represents a rectangle with width and heigh.
 * Allows for computing the area, scaling and comparison.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructor for the Rectangle class.
   *
   * @param w the width of the rectangle
   * @param h the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculates the area of the rectangle.
   *
   * @return the area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the factor to scale by
   * */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares 2 rectangles.
   *
   * @param other the other rectangle to compare with
   *
   * @return true if larger, false if not
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
