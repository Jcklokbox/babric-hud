package babrichud;
import org.lwjgl.opengl.GL11;
/** Use the exact native crosshair draw site and inverse blend function. Do not bind a texture, change colour or manipulate matrices. Fixed-function GL is already required by this client. */
public final class Reticle {
 private Reticle(){}
 public static void draw(int x,int y,float z,int radius){
  boolean textured=GL11.glIsEnabled(GL11.GL_TEXTURE_2D);
  if(textured)GL11.glDisable(GL11.GL_TEXTURE_2D);
  try{
   GL11.glBegin(GL11.GL_QUADS);
   try {
    quad(x-radius,y,x+1+radius,y+1,z);
    if(radius>0){quad(x,y-radius,x+1,y,z);quad(x,y+1,x+1,y+1+radius,z);}
   } finally {GL11.glEnd();}
  } finally {if(textured)GL11.glEnable(GL11.GL_TEXTURE_2D);}
 }
 // Non-overlapping rectangles: inverse blend applied exactly once per affected pixel.
 private static void quad(int x0,int y0,int x1,int y1,float z){
  GL11.glVertex3f(x0,y1,z);GL11.glVertex3f(x1,y1,z);GL11.glVertex3f(x1,y0,z);GL11.glVertex3f(x0,y0,z);
 }
}