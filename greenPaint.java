import org.code.neighborhood.*;

  /* The greenPaint class extends PainterPlus and creates
   * the main green and black pattern for the frog
   */
public class greenPaint extends PainterPlus {
  
  /* Paints a structured design using two colors.
   * Includes loops, conditionals, and movement
   * to create my art
   */
  public void paintGreen(String color1, String color2){
    setPaint(144);
    
    //variables to control loops
    int a = 0;
    int x = 0;
    int r = 0;
    int p = 0;
    int f = 0;

    // Initial positioning
    turnRight();
    while (a < 10){
      move();
      a++;
    }
    turnLeft();
    
    // Paint first top border with color1
    while(x < 10){
    move();
    paint(color1);
    x++;
    }

    // Shift position for main grid
    move();
    turnLeft();
    move();
    turnLeft();
    paint(color1);

    // Paint rows alternating color2 with spacing
    while(r < 5){
    int s = 0;
    while(s < 10){
      move();
      paint(color2);
      s++;
      
    }
      // Alternate row direction depending on facing direction
      if (isFacingWest()){
        move();
        paint(color1);
        turnRight();
        move();
        paint(color1);
        turnRight();
        r++;
      } else {
        move();
        paint(color1);
        turnLeft();
        move();
        paint(color1);
        turnLeft();
        r++;
        
      }
    }

    // Accent strip with sky blue + alternating color blocks
    paint("LightSkyBlue");
   while (p < 2){
     int g = 0;
     move();
     paint(color1);
     while (g < 3){
       move();
       paint(color2);
       g++;
     }
     move();
     paint(color1);
     p++;
   }
    // Lower section: alternating color blocks
    turnLeft();
    move();
    turnLeft();
    while (f < 2){
      int k = 0;
    paint(color1);
    while (k < 2){
      move();
      paint(color2);
      k++;
    }
    move();
    paint(color1);
      // Extra spacing after first repetition
    if (f < 1){
      move();
      move();
      move();
    }
    f++;
    }

    // Final details at the top of the frog head
    turnRight();
    move();
    turnRight();
    move();
    paint(color1);
    move();
    paint(color1);
    move();
    move();
    move();
    move();
    move();
    paint(color1);
    move();
    paint(color1);
  }
 }
  