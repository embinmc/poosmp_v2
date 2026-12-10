package embinmc.mod.poosmp.item.component;

import embinmc.mod.poosmp.client.screen.BiomeStickScreen;
import net.minecraft.client.Minecraft;

public class ClientComponent {
    static void openBiomeStickScreen() {
        // cant reference screen class in biome stick component, will crash on server startup
        Minecraft.getInstance().gui.setScreen(new BiomeStickScreen());
    }
}
