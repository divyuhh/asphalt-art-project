import org.code.neighborhood.*;

  /* The background class paints the canvas 
   * background to prepare for the main asphalt
   * art design
   */
public class background extends PainterPlus{

  /* Paints the background with the given color, 
   * filling all of the grid with a loop
   */
  public void paintBackground(String color){
    setPaint(144);
   int x = 0;
   paint(color);

    // Paint first row
    while(canMove()){
      move();
      paint(color);
    }

    // Paint the rest row by row
    while(x<5){
      turnRight();
      move();
      paint(color);
      turnRight();
      while(canMove()){
        move();
        paint(color);
        
      }
      turnLeft();
      move();
      paint(color);
      turnLeft();
      while(canMove()){
        move();
        paint(color);
      }
      x++;
      }
    
    // Finish last row
    turnRight();
    move();
    paint(color);
    turnRight();
    while(canMove()){
      move();
      paint(color);
    }
  }
  
}