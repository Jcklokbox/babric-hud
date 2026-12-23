package babrichud;
import java.util.function.Function;import net.minecraft.class_32;
public final class ModMenuIntegration implements io.github.prospector.modmenu.api.ModMenuApi {
 @Override public String getModId(){return "babric_hud";}
 @Override public Function<class_32,? extends class_32> getConfigScreenFactory(){return HudScreen::new;}
}
