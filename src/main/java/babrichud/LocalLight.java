package babrichud;
import net.minecraft.class_18;
import net.fabricmc.loader.api.FabricLoader;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

/** The optional provider's sample is presentation-only; never change world data. */
final class LocalLight {
    private static boolean resolved;
    private static MethodHandle source;
    static int merge(int nativeLevel, int portableLevel) {
        return portableLevel >= 0 && portableLevel <= 15 ? Math.max(nativeLevel,portableLevel) : nativeLevel;
    }
    static int at(class_18 level,int x,int y,int z,int nativeLevel) {
        if(!resolved){
            resolved=true;
            if(FabricLoader.getInstance().isModLoaded("emberlight_beta")){
                try {
                    Class<?> provider=Class.forName("emberlight.HeldLight",false,LocalLight.class.getClassLoader());
                    source=MethodHandles.publicLookup().findStatic(provider,"visualLevel",MethodType.methodType(int.class,class_18.class,int.class,int.class,int.class));
                } catch (ReflectiveOperationException | LinkageError | SecurityException unavailable) {
                    System.err.println("[Babric HUD] EmberLight portable-light API unavailable; using world light.");
                }
            }
        }
        if(source==null)return nativeLevel;
        try {return merge(nativeLevel,(int)source.invokeExact(level,x,y,z));}
        catch(Throwable failure){
            if(failure instanceof VirtualMachineError)throw (VirtualMachineError)failure;
            if(failure instanceof ThreadDeath)throw (ThreadDeath)failure;
            source=null; System.err.println("[Babric HUD] Portable-light provider failed; using world light: "+failure.getClass().getSimpleName());return nativeLevel;
        }
    }
    private LocalLight(){}
}
