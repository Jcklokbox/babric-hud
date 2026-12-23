package babrichud.mixin;
import babrichud.RuntimeHud;import net.minecraft.client.Minecraft;import org.spongepowered.asm.mixin.*;import org.spongepowered.asm.mixin.injection.*;import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(value=Minecraft.class,remap=false) abstract class ClientMixin {
 @Inject(method="method_2107(I)V",at=@At("HEAD"))private void bhClick(int button,CallbackInfo ci){if(button==0||button==1)RuntimeHud.touch();}
 @Inject(method="method_2137()V",at=@At("HEAD"))private void bhTick(CallbackInfo ci){RuntimeHud.tick((Minecraft)(Object)this);}
}
