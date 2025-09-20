import org.code.neighborhood.*;
public class PainterPlus extends Painter {

  // Turns the painter to the right
  public void turnRight(){
    turnLeft();
    turnLeft();
    turnLeft();
  }
  
  /*
   * Collects all paint from a bucket until it is empty.
   * This method keeps checking the current tile and
   * takes paint until no paint remains.
   */
  public void takeAllPaint(){
  while(isOnBucket()){
    takePaint();
  }

     }

  // Moves forward quickly until reaching an obstacle
  public void moveFast(){
    while(canMove()){
      move();
    }
     
  }
  
  // Paints until bucket is empty
  public void paintToEmpty(String color){
    while(hasPaint()){
      move();
      paint("white");
     
    }
  }
  // Paints a donut like shape
  public void paintDonut(String color){
    while(hasPaint()){
    move();
    paint("white");
    turnRight();
    move();
    paint("white");
  }
}
  // Paints a line forward until blocked
  public void paintLine(String color){
    while(canMove()){
      paint(color);
      move();
    }
  }
}
  


 

