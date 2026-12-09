package com.kazegear5.meteor.module;

import com.kazegear5.meteor.module.modules.movement.AutoPathfind;
import com.kazegear5.meteor.module.modules.player.NoFall;
import com.kazegear5.meteor.module.modules.render.FullBright;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Registre central de tous les modules. Singleton accessible via Modules.get().
 */
public class ModuleManager {

    private static final ModuleManager INSTANCE = new ModuleManager();

    private final List<Module> modules = new ArrayList<>();

    public static ModuleManager get() {
        return INSTANCE;
    }

    private ModuleManager() {}

    /** A appeler une fois depuis MeteorModClient#onInitializeClient(). */
    public void registerDefaults() {
        register(new FullBright());
        register(new AutoPathfind());
        register(new NoFall());

        // -> Ajouter ici tes propres modules (KillAura, ESP, Fly, etc.)
    }

    public void register(Module module) {
        modules.add(module);
        module.hookTick();
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Module> getModulesByCategory(Category category) {
        return modules.stream()
                .filter(m -> m.getCategory() == category)
                .sorted(Comparator.comparing(Module::getName))
                .toList();
    }

    public Optional<Module> getByName(String name) {
        return modules.stream()
                .filter(m -> m.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    public void handleKeyPress(int keyCode) {
        for (Module module : modules) {
            if (module.getKeyCode() == keyCode) {
                module.toggle();
            }
        }
    }
}
