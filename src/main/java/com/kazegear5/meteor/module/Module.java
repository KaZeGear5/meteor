package com.kazegear5.meteor.module;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

/**
 * Classe de base pour tout module/feature toggleable.
 *
 * Chaque module :
 *  - a un nom unique, une description, une categorie
 *  - peut etre active/desactive (toggle) via le ClickGUI ou une touche
 *  - recoit un tick client quand il est actif (onEnable/onTick/onDisable)
 *
 * Pour ajouter un nouveau module : extends Module, override onEnable/onDisable/onTick,
 * puis l'enregistrer dans ModuleManager#registerDefaults().
 */
public abstract class Module {

    protected final MinecraftClient mc = MinecraftClient.getInstance();

    private final String name;
    private final String description;
    private final Category category;

    private boolean enabled = false;
    private int keyCode = GLFW.GLFW_KEY_UNKNOWN; // touche d'activation rapide (optionnelle)

    public Module(String name, String description, Category category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    /** Appele une fois quand le module s'active. */
    public void onEnable() {}

    /** Appele une fois quand le module se desactive. */
    public void onDisable() {}

    /** Appele a chaque tick client tant que le module est actif. */
    public void onTick() {}

    public final void toggle() {
        enabled = !enabled;
        if (enabled) onEnable(); else onDisable();
    }

    public final void setEnabled(boolean value) {
        if (value == enabled) return;
        toggle();
    }

    public boolean isEnabled() {
        return enabled;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public int getKeyCode() {
        return keyCode;
    }

    public void setKeyCode(int keyCode) {
        this.keyCode = keyCode;
    }

    /**
     * Branche ce module sur le tick client de Fabric API.
     * Appele une seule fois par ModuleManager a l'enregistrement.
     */
    final void hookTick() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (enabled && client.player != null) {
                onTick();
            }
        });
    }
}
