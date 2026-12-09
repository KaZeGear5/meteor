package com.kazegear5.meteor.module.modules.render;

import com.kazegear5.meteor.module.Category;
import com.kazegear5.meteor.module.Module;

/**
 * Exemple de module simple : force la luminosite (gamma) au maximum.
 * Ne touche a aucun fichier moteur de rendu -> bonne premiere brique
 * pour comprendre le cycle enable/disable d'un Module.
 */
public class FullBright extends Module {

    private double previousGamma = 1.0;

    public FullBright() {
        super("FullBright", "Met la luminosite au maximum", Category.RENDER);
    }

    @Override
    public void onEnable() {
        previousGamma = mc.options.getGamma().getValue();
        mc.options.getGamma().setValue(15.0d);
    }

    @Override
    public void onDisable() {
        mc.options.getGamma().setValue(previousGamma);
    }
}
