package ru.ogorod.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.text.StringTextComponent;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.lwjgl.glfw.GLFW;

@Mod(OgorodClient.MODID)
public class OgorodClient {
    public static final String MODID = "ogorodclient";
    public static KeyBinding menuKey;

    public OgorodClient() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::clientSetup);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new VisualEvents());
    }

    private void clientSetup(FMLClientSetupEvent event) {
        ClientConfig.load();
        menuKey = new KeyBinding("key.ogorodclient.menu", GLFW.GLFW_KEY_RIGHT_SHIFT,
                "key.categories.ogorodclient");
        ClientRegistry.registerKeyBinding(menuKey);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END || menuKey == null) return;
        Minecraft mc = Minecraft.getInstance();
        while (menuKey.isPressed()) {
            if (mc.screen == null) mc.setScreen(new OgorodScreen());
            else if (mc.screen instanceof OgorodScreen) mc.setScreen(null);
        }
    }

    @SubscribeEvent
    public void onHud(RenderGameOverlayEvent.Text event) {
        Minecraft mc = Minecraft.getInstance();
        if (!ClientConfig.hud || mc.player == null || mc.options.hideGui) return;
        int x = 8, y = 8;
        mc.font.drawShadow(event.getMatrixStack(), "§aOGOROD CLIENT §7v1.0", x, y, 0xFFFFFF);
        mc.font.drawShadow(event.getMatrixStack(),
                "§7FPS: §f" + mc.getFps(), x, y + 12, 0xFFFFFF);
        mc.font.drawShadow(event.getMatrixStack(),
                String.format("§7XYZ: §f%.1f %.1f %.1f",
                        mc.player.getX(), mc.player.getY(), mc.player.getZ()),
                x, y + 24, 0xFFFFFF);
    }
}
