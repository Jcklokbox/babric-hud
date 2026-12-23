package babrichud;
public final class LightChecks {
 public static void main(String[] args){int n=0;for(int nativeLight=0;nativeLight<16;nativeLight++)for(int portable=-1;portable<=16;portable++){int expected=nativeLight;if(portable>=0&&portable<=15&&portable>expected)expected=portable;int v=LocalLight.merge(nativeLight,portable);if(expected!=v)throw new AssertionError(nativeLight+":"+portable);n++;}System.out.println("PASS "+n+" native/portable combinations, including disabled, override and invalid samples");}
}
