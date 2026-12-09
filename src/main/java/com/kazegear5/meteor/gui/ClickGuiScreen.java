package com.kazegear5.meteor.gui;

import com.kazegear5.meteor.module.Category;
import com.kazegear5.meteor.module.Module;
import com.kazegear5.meteor.module.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

/**
 * GUI minimaliste : une colonne de boutons par categorie, un bouton par module.
 * Suffisant comme fondation ; a remplacer plus tard par un vrai ClickGUI
 * (fenetres deplacables, rendu custom, sliders de settings par module...).
 */
public class ClickGuiScreen extends Screen {

    private static final int BUTTON_WIDTH = 120;
    private static final int BUTTON_HEIGHT = 18;
    private static final int PADDING = 4;

    public ClickGuiScreen() {
        super(Text.literal("Meteor"));
    }

    @Override
    protected void init() {
        int columnX = 10;

        for (Category category : Category.values()) {
            var modules = ModuleManager.get().getModulesByCategory(category);
            if (modules.isEmpty()) continue;

            int y = 10;
            for (Module module : modules) {
                addDrawableChild(ButtonWidget.builder(
                        buttonLabel(module),
                        button -> {
                            module.toggle();
                            button.setMessage(buttonLabel(module));
                        })
                        .dimensions(columnX, y, BUTTON_WIDTH, BUTTON_HEIGHT)
                        .build());
                y += BUTTON_HEIGHT + PADDING;
            }
            columnX += BUTTON_WIDTH + PADDING * 2;
        }
    }

    private Text buttonLabel(Module module) {
        String state = module.isEnabled() ? "ON" : "OFF";
        return Text.literal(module.getName() + " [" + state + "]");
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, "Meteor - ClickGUI", width / 2, 2, 0xFFFFFF);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
