package babrichud;
import java.nio.file.*;import java.util.*;
public class Checks {
 static int n=0;static void check(boolean yes,String message){++n;if(!yes)throw new AssertionError(message);}
 public static void main(String[] args)throws Exception{Settings s=new Settings();for(int p=0;p<3;p++){check(Animation.target(15,p)==1,"full vanilla");check(Animation.target(0,p)==Settings.FLOORS[p],"floor");for(int l=1;l<16;l++)check(Animation.target(l,p)>Animation.target(l-1,p),"monotonic");}
 Animation a=new Animation();s.hide=true;s.seconds=2;a.reset(0);a.update(0,0,s,false);check(a.offset()==0&&a.brightness==.32f,"dark join"); for(int i=1;i<200;i++)a.update(i*.01,0,s,false);check(a.offset()==0,"no early slide");a.update(2.12,0,s,false);check(a.offset()>0&&a.offset()<32,"slide");a.update(2.4,0,s,false);check(a.offset()==32&&a.heartOffset()==46,"hidden");a.wake(2.41);a.update(2.45,0,s,false);check(a.offset()>0&&a.offset()<32,"revealing");a.update(2.60,0,s,false);check(a.offset()==0,"shown");a.update(7,0,s,true);check(a.offset()==0&&a.brightness==.32f,"GUI maintains dark adaptation");a.reset(8);a.update(8,15,s,false);check(a.offset()==0&&a.brightness==1,"new world");for(int i=1;i<=200;i++)a.update(8+i*.01,0,s,false);check(a.brightness==.32f,"dim settled");for(int i=201;i<=400;i++)a.update(8+i*.01,15,s,false);check(a.brightness==1,"bright settled");s.dim=false;a.update(14,0,s,false);check(a.brightness==1&&a.offset()==32,"independence");s.hide=false;a.update(15,0,s,false);check(a.offset()==0&&a.brightness==1,"both off");
 for(int p=0;p<3;p++){Animation z=new Animation();z.reset(0);s.dim=true;s.preset=p;z.update(0,0,s,false);check(Math.abs(z.brightness-Settings.FLOORS[p])<.00001,"hotbar floor");float prev=z.brightness;for(int k=1;k<=50;k++){z.update(k*.02,15,s,false);float v=z.brightness;check(v>=prev&&v<=1&&v-prev<.12,"no overshoot or flash");prev=v;}check(z.brightness==1,"full bar bright");}
 s=new Settings();s.hide=true;s.seconds=1;
 for(double frameStep:new double[]{.008,.0167,.0417,.12,.43})for(int mode=0;mode<3;mode++){
  s.reticle=mode;Animation cr=new Animation();cr.reset(0);cr.update(0,0,s,false);int before=4;double now=0;
  check(cr.reticleRadius(s,false,false)==-1,"initial reticle");
  for(int k=0;k<200;k++){now+=frameStep;cr.update(now,0,s,false);int value=cr.reticleRadius(s,false,false);if(value<0)value=4;
   check(before-value>=0&&before-value<=1,"shrink by at most one per frame");before=value;}
  check(before==(mode==2?4:mode),"idle shape");check(cr.reticleRadius(s,true,false)==-1,"GUI");check(cr.reticleRadius(s,false,true)==-1,"third person");
  for(int k=0;k<80;k++){now+=frameStep;cr.wake(now);cr.update(now,0,s,false);int value=cr.reticleRadius(s,false,false);if(value<0)value=4;
   check(value-before>=0&&value-before<=1,"wake by at most one per frame");before=value;}check(before==4,"back to original");
 }
 // Interrupt each inward phase just after it appears: a wake should reverse from
 // that exact visible radius, not reinitialize to full or skip the next radius.
 for(int stop=1;stop<=3;stop++){
  s.reticle=0;s.hide=true;Animation cr=new Animation();cr.reset(0);cr.update(0,0,s,false);double t=1;int r=4;
  for(int n0=0;n0<400&&r>stop;n0++){t+=.01;cr.update(t,0,s,false);int raw=cr.reticleRadius(s,false,false);r=raw<0?4:raw;}
  check(r==stop,"arrived at intermediate pose");cr.wake(t);int raw=cr.reticleRadius(s,false,false);check(raw==stop,"wake must not jump at reversal");
  for(int n0=0;n0<60;n0++){t+=.01;cr.wake(t);cr.update(t,0,s,false);raw=cr.reticleRadius(s,false,false);int next=raw<0?4:raw;check(next>=r&&next-r<=1,"reversal monotonic and bounded");r=next;}
  check(r==4,"reversal ended at full vanilla");
 }
 s.reticle=1;s.hide=false;
 Path path=Files.createTempDirectory("hud-config-test").resolve("config.properties");s.dim=false;s.preset=2;s.seconds=37;s.save(path);Settings q=Settings.read(path);check(q.reticle==1&&q.seconds==37&&q.preset==2&&!q.dim&&!q.hide,"roundtrip");Files.write(path,Arrays.asList("hotbar.idleSeconds=999","light.preset=garbage","hotbar.autoHide=typo"));q=Settings.read(path);check(q.reticle==0&&q.seconds==120&&q.preset==1&&!q.hide,"malformed");Files.delete(path);Files.delete(path.getParent());System.out.println("PASS "+n+" checks");}
}
