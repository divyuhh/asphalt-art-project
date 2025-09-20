import org.code.neighborhood.*;

  /* NeighborhoodRunner is the main driver class. 
   * It creates painters and uses the background, 
   * greenpaint, and face subclasses to build the 
   * full asphalt art design.
   */

public class NeighborhoodRunner {
  
  public static void main(String[] args) {

    // Declares background and face
    background divya = new background();
    face abel = new face();
    
    // Paint the background
    divya.paintBackground("LightSkyBlue");

    // Paints the green and black of the frog
    abel.paintGreen("black","ForestGreen");

    // Paints the face of the frog 
    abel.frogFace("black","HotPink");
    
  }
}