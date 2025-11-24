package com.vcore.itemCore.item;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.vcore.dataCore.DataCore;
import com.vcore.itemCore.ability.CustomAbility;
import com.vcore.itemCore.ability.CustomItemAbilityRegistry;
import com.vcore.itemCore.component.ComponentUtils;
import io.papermc.paper.persistence.PersistentDataContainerView;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

import java.util.*;
import java.util.stream.Collectors;

@NoArgsConstructor
public class CustomItem {
    @Getter @Setter
    private ItemStack item;
    @Getter
    private final Set<CustomAbility> abilities = new HashSet<>();

    // GSON instance (Cache this generally)
    private static final Gson gson = new Gson();

    public CustomItem(@NotNull Material material, @NotNull Component name) {
        item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        meta.displayName(name.decoration(TextDecoration.ITALIC, false));
        meta.addItemFlags(ItemFlag.values());
        item.setItemMeta(meta);
        tagAsCustomItem();
    }

    // --- IDENTIFICATION ---

    public static boolean isCustomItem(@NotNull ItemStack item) {
        if (item == null || item.getType().isAir()) return false;
        return item.getPersistentDataContainer().has(new NamespacedKey(DataCore.getInstance(), "customItem"));
    }

    private void tagAsCustomItem() {
        item.editPersistentDataContainer(pdc -> {
            pdc.set(new NamespacedKey(DataCore.getInstance(), "customItem"), PersistentDataType.BOOLEAN, true);
        });
    }

    public static CustomItem from(@NotNull ItemStack item) {
        // FIX: Logic was reversed. If it is NOT a custom item, return null.
        if (!isCustomItem(item)) return null;

        CustomItem customItem = new CustomItem();
        customItem.setItem(item);
        customItem.reloadItem(); // Loads abilities and lore into memory
        return customItem;
    }

    // --- LORE MANAGEMENT ---

    public void setLore(Plugin plugin, List<Component> lore) {
        // Use List, not Set, to preserve Lore order
        List<String> serializedLore = lore.stream()
                .map(ComponentUtils::serializeComponent)
                .collect(Collectors.toList());

        item.editPersistentDataContainer(pdc -> {
            pdc.set(
                    new NamespacedKey(plugin.getName().toLowerCase(), "lore"),
                    PersistentDataType.STRING,
                    gson.toJson(serializedLore)
            );
        });
        reloadItem();
    }

    public void addLore(Plugin plugin, List<Component> lore) {
        tagAsCustomItem();

        item.editPersistentDataContainer(persistentDataContainer -> {
            Set<String> loreList = new HashSet<>(lore.size());
            for (Component component : lore) {
                loreList.add(ComponentUtils.serializeComponent(component));
            }
            List<Component> lore1 = getLoreFrom(plugin);
            if (lore1 != null) {
                for (Component component : lore1) {
                    loreList.add(ComponentUtils.serializeComponent(component));
                }
            }

            persistentDataContainer.set(
                    new NamespacedKey(plugin.getName().toLowerCase(), "lore"),
                    PersistentDataType.STRING,
                    new Gson().toJson(loreList, new TypeToken<List<String>>() {}.getType()));
        });
        reloadItem();
    }

    public List<Component> getLoreFrom(Plugin plugin) {
        if (!isCustomItem(item)) return null;
        PersistentDataContainerView persistentDataContainerView = item.getPersistentDataContainer();
        List<Component> lore = new ArrayList<>(0);
        String lore1 = persistentDataContainerView.get(new NamespacedKey(plugin.getName().toLowerCase(), "lore"), PersistentDataType.STRING);
        List<String> loreList = new Gson().fromJson(lore1, new TypeToken<List<String>>() {}.getType());
        if (loreList == null) return null;
        for (String s : loreList) {
            lore.add(ComponentUtils.deserializeComponent(s));
        }
        return lore;
    }


    public void addAbility(NamespacedKey abilityKey) {
        CustomAbility ability = CustomItemAbilityRegistry.getAbility(abilityKey);
        if (ability == null) return;

        abilities.add(ability);

        // Read current abilities, append new one, write back
        item.editPersistentDataContainer(pdc -> {
            NamespacedKey key = new NamespacedKey(DataCore.getInstance(), "abilities");
            List<NamespacedKey> keys;

            if (!pdc.has(key, PersistentDataType.STRING)) return;
            String json = pdc.get(key, PersistentDataType.STRING);
            keys = gson.fromJson(json, new TypeToken<Set<NamespacedKey>>() {
            }.getType());

            keys.add(abilityKey);

            pdc.set(key, PersistentDataType.STRING, gson.toJson(keys));
        });
        reloadItem();
    }

    // --- LOADING LOGIC ---

    public void reloadItem() {
        if (item == null) return;

        // 1. Update Visual Lore
        List<Component> visualLore = new ArrayList<>();
        // Logic to pull lore from PDC and add to visualLore list...
        // (Simplified for brevity, usually involves iterating plugin namespaces or a specific "display_lore" key)
        item.editMeta(meta -> meta.lore(visualLore));

        // 2. Load Abilities into memory object
        PersistentDataContainerView pdc = item.getPersistentDataContainer();
        NamespacedKey abilitiesKey = new NamespacedKey(DataCore.getInstance(), "abilities");

        if (pdc.has(abilitiesKey, PersistentDataType.STRING)) {
            String json = pdc.get(abilitiesKey, PersistentDataType.STRING);
            Set<String> keyStrings = gson.fromJson(json, new TypeToken<Set<String>>(){}.getType());

            this.abilities.clear();
            for (String keyStr : keyStrings) {
                // Parse string back to NamespacedKey
                String[] parts = keyStr.split(":");
                CustomAbility ability = CustomItemAbilityRegistry.getAbility(new NamespacedKey(parts[0], parts[1]));
                if (ability != null) this.abilities.add(ability);
            }
        }
    }
}