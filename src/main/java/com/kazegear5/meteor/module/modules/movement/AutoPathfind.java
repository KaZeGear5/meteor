package com.kazegear5.meteor.module.modules.movement;

import baritone.api.BaritoneAPI;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.utils.BetterBlockPos;
import com.kazegear5.meteor.module.Category;
import com.kazegear5.meteor.module.Module;

/**
 * Pont entre Meteor et Baritone : active/desactive le pathfinding Baritone
 * et expose un point d'entree pour fixer une destination (goBackToSpawn,
 * goTo(x,y,z), etc.) depuis le ClickGUI ou une commande plus tard.
 *
 * Necessite baritone-api-fabric-<version>.jar dans libs/ (voir build.gradle).
 */
public class AutoPathfind extends Module {

    public AutoPathfind() {
        super("AutoPathfind", "Delegue le deplacement a Baritone", Category.MOVEMENT);
    }

    @Override
    public void onEnable() {
        if (mc.player == null) return;
        // Exemple : revenir vers le point (0,64,0). A remplacer par ta propre
        // logique (lire une coordonnee saisie dans le GUI, suivre un joueur, etc.)
        BetterBlockPos target = new BetterBlockPos(0, 64, 0);
        BaritoneAPI.getProvider()
                .getPrimaryBaritone()
                .getCustomGoalProcess()
                .setGoalAndPath(new GoalBlock(target));
    }

    @Override
    public void onDisable() {
        BaritoneAPI.getProvider()
                .getPrimaryBaritone()
                .getPathingBehavior()
                .cancelEverything();
    }

    /** Appelable depuis le GUI pour changer la destination sans desactiver/reactiver. */
    public void goTo(int x, int y, int z) {
        BaritoneAPI.getProvider()
                .getPrimaryBaritone()
                .getCustomGoalProcess()
                .setGoalAndPath(new GoalBlock(new BetterBlockPos(x, y, z)));
    }
}
