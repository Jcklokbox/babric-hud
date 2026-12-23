package babrichud;
import java.nio.file.*; import java.io.*; import net.fabricmc.loader.api.FabricLoader; import net.minecraft.*; import net.minecraft.client.Minecraft; import org.lwjgl.input.*;
public final class RuntimeHud {
 public static Settings config; static final Animation state=new Animation(); private static Object world,player; private static int slot=-1,id=-1,count=-1,damage=-1,health=-1,lastLight=0; private static boolean chordDown;
 private static Path file(){return FabricLoader.getInstance().getConfigDir().resolve("babric-hud.properties");}
 public static Settings get(){if(config==null){try{config=Settings.read(file());}catch(IOException e){System.err.println("[Babric HUD] Settings could not be read: "+e);config=new Settings();}}return config;}
 public static boolean save(Settings settings){try{settings.save(file());config=settings;state.reset(time());return true;}catch(IOException e){System.err.println("[Babric HUD] Save failed: "+e);return false;}}
 static double time(){return System.nanoTime()*1e-9;}
 public static void touch(){state.wake(time());}
 public static void tick(Minecraft mc){if(!Keyboard.isCreated())return;boolean down=(Keyboard.isKeyDown(Keyboard.KEY_LCONTROL)||Keyboard.isKeyDown(Keyboard.KEY_RCONTROL))&&(Keyboard.isKeyDown(Keyboard.KEY_LSHIFT)||Keyboard.isKeyDown(Keyboard.KEY_RSHIFT))&&Keyboard.isKeyDown(Keyboard.KEY_H);if(down&&!chordDown&&mc.field_2816==null){mc.method_2112(new HudScreen(null));}chordDown=down;}
 public static void begin(Minecraft mc){
  double now=time();if(mc.field_2806==null||mc.field_2804==null){state.reset(now);world=null;player=null;return;}
  if(world!=mc.field_2804||player!=mc.field_2806){world=mc.field_2804;player=mc.field_2806;state.reset(now);slot=-1;health=-1;lastLight=0;}
  class_40 p=mc.field_2806; int sl=p.field_519.field_747;class_31 item=(sl>=0&&sl<p.field_519.field_745.length)?p.field_519.field_745[sl]:null;
  int i=item==null?-1:item.field_753,c=item==null?-1:item.field_751,d=item==null?-1:item.method_722();
  boolean gui=mc.field_2816!=null; if(p.field_1036!=health||sl!=slot||i!=id||c!=count||d!=damage||gui)state.wake(now);
  if(!gui&&Keyboard.isCreated())for(int k=Keyboard.KEY_1;k<=Keyboard.KEY_9;k++)if(Keyboard.isKeyDown(k)){state.wake(now);break;}
  if(!gui&&Mouse.isCreated()&&(Mouse.isButtonDown(0)||Mouse.isButtonDown(1)))state.wake(now);
  slot=sl;id=i;count=c;damage=d;health=p.field_1036;Settings s=get();
  if(s.dim){int x=(int)Math.floor(p.field_1600),z=(int)Math.floor(p.field_1602),y=Settings.clamp((int)Math.floor(p.field_1610.field_130+.66*(p.field_1610.field_133-p.field_1610.field_130)),0,127);
  if(mc.field_2804.method_239(x,y,z)){int nativeLevel=mc.field_2804.method_255(x,y,z);lastLight=gui?nativeLevel:LocalLight.at(mc.field_2804,x,y,z,nativeLevel);}}
  state.update(now,lastLight,s,gui);Tint.begin(gui||!s.dim?1:state.brightness);
 }
 public static int crosshairRadius(Minecraft mc){return state.reticleRadius(get(),mc.field_2816!=null,mc.field_2824.field_1442);}
 public static int heartOffset(){return state.heartOffset();}
 public static int offset(){return state.offset();}
 public static void end(){Tint.end();}
}
