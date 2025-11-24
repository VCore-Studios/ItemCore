package com.vcore.itemCore.ability;

import lombok.Getter;
import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;

public class CustomItemAbilityRegistry {
    @Getter
    private static final Map<NamespacedKey, CustomAbility> abilities = new HashMap<>(0);

    public static void register(@NotNull NamespacedKey namespacedKey, @NotNull CustomAbility ability) {
        abilities.put(namespacedKey, ability);
    }

    public static CustomAbility getAbility(@NotNull NamespacedKey namespacedKey) {
        return abilities.get(namespacedKey);
    }
}
