package babrichud.mixin;
import babrichud.RuntimeHud;import net.minecraft.client.Minecraft;import net.minecraft.class_588;import org.spongepowered.asm.mixin.*;import org.spongepowered.asm.mixin.injection.*;import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(value=class_588.class,remap=false) abstract class HudMixin extends net.minecraft.class_584 {
 @Shadow private Minecraft field_2547;
 @Inject(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lorg/lwjgl/opengl/GL11;glColor4f(FFFF)V",ordinal=0))private void bhStart(float f,boolean b,int x,int y,CallbackInfo ci){RuntimeHud.begin(field_2547);}
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=0),index=1)private int bhBar(int y){return y+RuntimeHud.offset();}
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=1),index=1)private int bhBorder(int y){return y+RuntimeHud.offset();}
 // Only vanilla's reticle draw (ordinal 2), never an extra overlay or a menu render hook.
 @Redirect(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=2))
 private void bhReticle(class_588 hud,int x,int y,int u,int v,int w,int h){
   int r=RuntimeHud.crosshairRadius(field_2547);
   if(r<0){hud.method_1936(x,y,u,v,w,h);return;}
   // End poses use the same anchored 1- or 5-cell shape as 1.2.0, including for hollow resource-pack reticles.
   if(r==0 || (r==1 && RuntimeHud.get().reticle==1)){babrichud.Reticle.draw(x+7,y+7,field_2522,r);return;}
   // Intermediate poses crop, not rescale: surviving pixels never move, fade or blur.
   int margin=7-r,side=2*r+1;
   hud.method_1936(x+margin,y+margin,u+margin,v+margin,side,side);
 }
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1948(IIIF)V"),index=2)private int bhItem(int y){return y+RuntimeHud.offset();}
 // Only the three armor tile draws in vanilla (full, half, empty). Never move oxygen bubbles.
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=3),index=1)private int bhArmor3(int y){return y+RuntimeHud.heartOffset();}
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=4),index=1)private int bhArmor4(int y){return y+RuntimeHud.heartOffset();}
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=5),index=1)private int bhArmor5(int y){return y+RuntimeHud.heartOffset();}
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=6),index=1)private int bhHealth6(int y){return y+RuntimeHud.heartOffset();}
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=7),index=1)private int bhHealth7(int y){return y+RuntimeHud.heartOffset();}
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=8),index=1)private int bhHealth8(int y){return y+RuntimeHud.heartOffset();}
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=9),index=1)private int bhHealth9(int y){return y+RuntimeHud.heartOffset();}
 @ModifyArg(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_588;method_1936(IIIIII)V",ordinal=10),index=1)private int bhHealth10(int y){return y+RuntimeHud.heartOffset();}
 @Inject(method="method_1946(FZII)V",at=@At(value="INVOKE",target="Lnet/minecraft/class_583;method_1927()V",shift=At.Shift.AFTER))private void bhEnd(float f,boolean b,int x,int y,CallbackInfo ci){RuntimeHud.end();}
 @Inject(method="method_1946(FZII)V",at=@At("RETURN"))private void bhReturn(float f,boolean b,int x,int y,CallbackInfo ci){RuntimeHud.end();}
}
