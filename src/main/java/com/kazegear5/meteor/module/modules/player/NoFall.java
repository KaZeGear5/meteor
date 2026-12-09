package com.kazegear5.meteor.module.modules.player;

import com.kazegear5.meteor.module.Category;
import com.kazegear5.meteor.module.Module;

/**
 * Stub volontairement minimal : montre comment un module qui doit agir sur
 * la logique coeur du jeu (ici, annuler les degats de chute) s'appuie sur un
 * Mixin plutot que sur l'API publique. Le flag isEnabled() ci-dessous est
 * ce que ton Mixin doit lire (ex: dans LivingEntity#handleFallDamage).
 *
 * Etapes pour le rendre fonctionnel :
 *  1. Creer com.kazegear5.meteor.mixin.LivingEntityMixin
 *  2. @Inject(method = "handleFallDamage", at = @At("HEAD"), cancellable = true)
 *  3. Si (Object) this == mc.player et Modules.get().getByName("NoFall")
 *     .filter(Module::isEnabled).isPresent() -> ci.cancel()
 *  4. Ajouter "LivingEntityMixin" dans meteor.mixins.json -> "client": [...]
 */
public class NoFall extends Module {

    public NoFall() {
        super("NoFall", "Annule les degats de chute (necessite un Mixin)", Category.PLAYER);
    }
}
