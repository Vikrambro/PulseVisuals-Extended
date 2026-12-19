package dev.pulsevisuals;

import dev.pulsevisuals.config.ConfigManager;
import dev.pulsevisuals.gui.ClickGuiScreen;
import dev.pulsevisuals.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import org.lwjgl.glfw.GLFW;

public final class PulseVisualsClient implements ClientModInitializer {
    public static final String MOD_ID = "pulsevisuals";
    private static KeyMapping openGui;

    @Override public void onInitializeClient() {
        ConfigManager.load();
        ModuleManager.registerDefaults();
        openGui = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.pulsevisuals.open_gui", GLFW.GLFW_KEY_F7,
                KeyMapping.Category.MISC));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.consumeClick()) {
                Minecraft.getInstance().setScreen(new ClickGuiScreen());
            }
        });
        Runtime.getRuntime().addShutdownHook(new Thread(ConfigManager::save));
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
