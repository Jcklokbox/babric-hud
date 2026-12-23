package babrichud;
import java.nio.file.*; import java.io.*; import java.util.Properties;
public final class Settings {
 public static final String[] NAMES={"Soft","Balanced","Atmospheric"};
 public static final String[] RETICLES={"Dot","Small cross","Vanilla"};
 public static final float[] FLOORS={.54f,.32f,.20f};
 public boolean dim=true, hide=false;
 public int preset=1, seconds=8, reticle=0;
 public Settings copy(){Settings n=new Settings(); n.dim=dim;n.hide=hide;n.preset=preset;n.seconds=seconds;n.reticle=reticle;return n;}
 public static int clamp(int x,int a,int b){return Math.max(a,Math.min(x,b));}
 private static int integer(Properties p,String key,int fallback,int a,int b){try{return clamp(Integer.parseInt(p.getProperty(key,"")),a,b);}catch(NumberFormatException e){return fallback;}}
 private static boolean flag(Properties p,String key,boolean fallback){String t=p.getProperty(key,"");return t.equalsIgnoreCase("true")||(!t.equalsIgnoreCase("false")&&fallback);}
 public static Settings read(Path file) throws IOException {Settings s=new Settings();if(!Files.isRegularFile(file))return s; Properties p=new Properties();try(InputStream in=Files.newInputStream(file)){p.load(in);}catch(IllegalArgumentException ex){throw new IOException("Malformed settings",ex);}s.dim=flag(p,"light.enabled",s.dim);s.hide=flag(p,"hotbar.autoHide",s.hide);s.preset=integer(p,"light.preset",s.preset,0,NAMES.length-1);s.seconds=integer(p,"hotbar.idleSeconds",s.seconds,1,120);s.reticle=integer(p,"hotbar.idleCrosshair",s.reticle,0,2);return s;}
 public void save(Path path)throws IOException{Path file=path.toAbsolutePath();Files.createDirectories(file.getParent()); Properties p=new Properties();p.setProperty("light.enabled",""+dim);p.setProperty("light.preset",""+preset);p.setProperty("hotbar.autoHide",""+hide);p.setProperty("hotbar.idleSeconds",""+seconds); p.setProperty("hotbar.idleCrosshair",""+reticle); Path tmp=Files.createTempFile(file.getParent(),"babric-hud-",".tmp");try {try(OutputStream out=Files.newOutputStream(tmp)){p.store(out,"Babric HUD: 0=Soft, 1=Balanced, 2=Atmospheric. Idle seconds: 1..120.");}try{Files.move(tmp,file,StandardCopyOption.REPLACE_EXISTING,StandardCopyOption.ATOMIC_MOVE);}catch(AtomicMoveNotSupportedException e){Files.move(tmp,file,StandardCopyOption.REPLACE_EXISTING);}}finally{Files.deleteIfExists(tmp);}}
}
