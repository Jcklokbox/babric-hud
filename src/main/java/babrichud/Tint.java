package babrichud;
import java.nio.ByteBuffer; import org.lwjgl.BufferUtils;import org.lwjgl.opengl.*;import static org.lwjgl.opengl.GL11.*;import static org.lwjgl.opengl.GL13.*;
/** Grey multiply after the regular texture and vertex colour; no change to depth or alpha. */
final class Tint {
 private static int unit,texture,level=-1,previousBinding,previousEnv;private static boolean active;private static Object context;private static final ByteBuffer pixel=BufferUtils.createByteBuffer(4);
 static void begin(float brightness){if(active)end();int v=Math.round(255*brightness);if(v>=255)return;ContextCapabilities caps=GLContext.getCapabilities();if(caps!=context){context=caps;texture=0;level=-1;}if(!caps.OpenGL13||glGetInteger(GL_ACTIVE_TEXTURE)!=GL_TEXTURE0)return;
 int n=glGetInteger(GL_MAX_TEXTURE_UNITS);if(n<2)return;unit=GL_TEXTURE0+n-1;glActiveTexture(unit);boolean occupied=glIsEnabled(GL_TEXTURE_2D)||glIsEnabled(GL_TEXTURE_1D)||glIsEnabled(GL12.GL_TEXTURE_3D)||glIsEnabled(GL_TEXTURE_CUBE_MAP);
 if(occupied){glActiveTexture(GL_TEXTURE0);return;}previousBinding=glGetInteger(GL_TEXTURE_BINDING_2D);previousEnv=glGetTexEnvi(GL_TEXTURE_ENV,GL_TEXTURE_ENV_MODE);
 if(texture==0)texture=glGenTextures();glBindTexture(GL_TEXTURE_2D,texture);
 if(level!=v){pixel.clear();pixel.put((byte)v).put((byte)v).put((byte)v).put((byte)255).flip();
 if(level<0){glTexParameteri(GL_TEXTURE_2D,GL_TEXTURE_MIN_FILTER,GL_NEAREST);glTexParameteri(GL_TEXTURE_2D,GL_TEXTURE_MAG_FILTER,GL_NEAREST);glTexImage2D(GL_TEXTURE_2D,0,GL_RGBA,1,1,0,GL_RGBA,GL_UNSIGNED_BYTE,pixel);}
 else glTexSubImage2D(GL_TEXTURE_2D,0,0,0,1,1,GL_RGBA,GL_UNSIGNED_BYTE,pixel);level=v;}
 glTexEnvi(GL_TEXTURE_ENV,GL_TEXTURE_ENV_MODE,GL_MODULATE);glEnable(GL_TEXTURE_2D);active=true;glActiveTexture(GL_TEXTURE0);
 }
 static void end(){if(!active)return;int prev=glGetInteger(GL_ACTIVE_TEXTURE);glActiveTexture(unit);glDisable(GL_TEXTURE_2D);glTexEnvi(GL_TEXTURE_ENV,GL_TEXTURE_ENV_MODE,previousEnv);glBindTexture(GL_TEXTURE_2D,previousBinding);glActiveTexture(prev);active=false;}
}
