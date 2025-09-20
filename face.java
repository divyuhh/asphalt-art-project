import org.code.neighborhood.*;

/* The face class extends greenPaint and creates 
 * a frog face design as part of the asphalt art
 */
public class face extends greenPaint {

  /* Paints a frog face with two different colors.
   * Uses loops and conditionals to draw the eyes,
   * mouth, and blush features of the frog
   */
  public void frogFace (String color1, String color3){
    int z = 0;

    // Move to starting location for face
    turnRight();
    move();
    turnRight();
    move();
    turnLeft();
    move();

    // Start painting an eye
    paint(color1);
    move();
    paint(color1);
    move();

    // Paints right blush
    paint(color3);
    turnLeft();
    move();
    paint(color3);
    turnRight();
    move();
    turnRight();
    move();
    move();
    // Paints mouth
    while (z < 4){
      paint(color1);
      move();
      z++;
    }
    // Paints left blush
    turnRight();
    move();
    paint(color3);
    turnLeft();
    move();
    paint(color3);
    turnLeft();
    turnLeft();
    move();
    turnLeft();
    move();
    // Finishes eye 
    paint(color1);
    move();
    paint(color1);

    // Move quickly so we can see the whole design
    moveFast();
  }
  
}