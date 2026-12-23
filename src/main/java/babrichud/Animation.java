package babrichud;
public final class Animation {
 public float brightness=1, hidden=0;
 private int arm=4, travel=0;
 private double elapsedStep=0;
 // Distinct poses, not subpixel scaling. Ranges stay perceptible even at low frame rates.
 private void resetArm(){arm=4;travel=0;elapsedStep=0;}
 private void moveArm(int goal,double dt){int direction=Integer.compare(goal,arm);
  if(direction==0){travel=0;elapsedStep=0;return;}
  if(direction!=travel){travel=direction;elapsedStep=0;}
  double interval=(direction<0?.08:.065);elapsedStep+=Math.min(dt,interval);
  if(elapsedStep+1e-9>=interval){arm+=direction;elapsedStep=Math.max(0,elapsedStep-interval);}
 }
 private double frame=Double.NaN,seen;
 public static float target(int light,int preset){float x=Settings.clamp(light,0,15)/15f,f=Settings.FLOORS[Settings.clamp(preset,0,2)];return f+(1-f)*x;}
 public void reset(double now){brightness=1;hidden=0;resetArm();frame=Double.NaN;seen=now;}
 public void wake(double now){seen=now;}
 public void update(double now, int light, Settings s, boolean gui){float t=s.dim?target(light,s.preset):1; boolean first=Double.isNaN(frame);double dt=first?0:Math.min(.25,Math.max(0,now-frame));frame=now;if(gui||!s.hide)seen=now;
 if(first||!s.dim)brightness=t;else {brightness+=(t-brightness)*(float)(-Math.expm1(-dt/.16));if(Math.abs(t-brightness)<.002f)brightness=t;}
 boolean dismiss=s.hide&&!gui&&now-seen>=s.seconds;if(first||gui||!s.hide||s.reticle==2)resetArm();else moveArm(dismiss?(s.reticle==0?0:1):4,dt);
 if(gui||!s.hide||first)hidden=0;else hidden=Math.max(0,Math.min(1,hidden+(float)(dismiss?dt/.28:-dt/.13))); }
 /** -1 uses the original draw call; otherwise radius is measured in scaled GUI pixels. */
 public int reticleRadius(Settings s,boolean gui,boolean thirdPerson){if(!s.hide||gui||thirdPerson||s.reticle==2||arm>=4)return -1;return arm;}
 private float slide(){return hidden*hidden*(3-2*hidden);}
 public int offset(){return Math.round(32*slide());}
 // The heart row starts 32px above the edge vs. the 22px-tall bar. Normalize their exit times.
 public int heartOffset(){return Math.round(46*slide());}
}
