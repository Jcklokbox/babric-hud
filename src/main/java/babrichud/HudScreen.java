package babrichud;
import net.minecraft.*;import org.lwjgl.input.Keyboard;
public final class HudScreen extends class_32 {
 private final class_32 parent;private Settings s; private String error="";
 public HudScreen(class_32 parent){this.parent=parent; s=RuntimeHud.get().copy();}
 private void btn(int id,int dx,int dy,int width,String label){field_154.add(new class_33(id,field_152/2+dx,field_153/2+dy,width,20,label));}
 @Override public void method_119(){field_154.clear();btn(0,-100,-74,200,"Adaptive brightness: "+(s.dim?"ON":"OFF"));btn(1,-100,-51,200,"Light preset: "+Settings.NAMES[s.preset]);btn(2,-100,-28,200,"Auto-hide hotbar: "+(s.hide?"ON":"OFF"));btn(3,-100,-5,40,"-");btn(5,-57,-5,114,"Idle: "+s.seconds+" sec");btn(4,60,-5,40,"+");btn(8,-100,18,200,"Idle crosshair: "+Settings.RETICLES[s.reticle]);btn(6,-100,48,97,"Save");btn(7,3,48,97,"Cancel");}
 @Override protected void method_120(class_33 b){int step=(Keyboard.isKeyDown(Keyboard.KEY_LSHIFT)||Keyboard.isKeyDown(Keyboard.KEY_RSHIFT))?5:1;switch(b.field_1373){case 0:s.dim=!s.dim;break;case 1:s.preset=(s.preset+1)%3;break;case 2:s.hide=!s.hide;break;case 3:s.seconds=Settings.clamp(s.seconds-step,1,120);break;case 4:s.seconds=Settings.clamp(s.seconds+step,1,120);break;case 5:return;case 8:s.reticle=(s.reticle+1)%Settings.RETICLES.length;break;case 6:if(!RuntimeHud.save(s)){error="Could not save configuration.";break;}case 7:field_151.method_2112(parent);return;default:return;}method_119();}
 @Override protected void method_117(char c,int key){if(key==Keyboard.KEY_ESCAPE){field_151.method_2112(parent);return;}super.method_117(c,key);}
 @Override public void method_118(int x,int y,float t){method_134();method_1934(field_156,"Babric HUD",field_152/2,field_153/2-96,0xffffff);method_1934(field_156,error.isEmpty()?"Shift + / - : 5 seconds":error,field_152/2,field_153/2+74,error.isEmpty()?0xa0a0a0:0xff7777);super.method_118(x,y,t);}
}
