package com.vcore.itemCore.ability;

import lombok.Getter;
import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class AbilityCastEventRegistry {
    @Getter
    private static final Map<NamespacedKey, AbilityCastEvent<?>> abilities = new HashMap<>(0);

    public static void register(@NotNull NamespacedKey namespacedKey, @NotNull AbilityCastEvent<?> ability) {
        abilities.put(namespacedKey, ability);
    }

    public static AbilityCastEvent<?> getAbilityCastEvent(@NotNull NamespacedKey namespacedKey) {
        return abilities.get(namespacedKey);
    }
}
