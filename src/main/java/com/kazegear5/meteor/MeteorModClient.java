package com.kazegear5.meteor;

import com.kazegear5.meteor.gui.ClickGuiScreen;
import com.kazegear5.meteor.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class MeteorModClient implements ClientModInitializer {

    private static KeyBinding openGuiKey;

    @Override
    public void onInitializeClient() {
        // 1. Enregistrement de tous les modules (voir ModuleManager#registerDefaults)
        ModuleManager.get().registerDefaults();

        // 2. Touche par defaut pour ouvrir le ClickGUI : Right Shift
        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.meteor.open_gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.meteor"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new ClickGuiScreen());
                }
            }
        });
    }
}
