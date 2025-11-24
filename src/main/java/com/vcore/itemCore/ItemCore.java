package com.vcore.itemCore;

import com.vcore.dataCore.serializer.SerializerRegistry;
import com.vcore.itemCore.player.PlayerEventListener;
import com.vcore.itemCore.serializer.NamespacedKeyDeserializer;
import com.vcore.itemCore.serializer.NamespacedKeySerializer;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public final class ItemCore extends JavaPlugin {

    @Override
    public void onEnable() {
        // Plugin startup logic
        this.getServer().getPluginManager().registerEvents(new PlayerEventListener(), this);
        SerializerRegistry.register(NamespacedKey.class, new NamespacedKeyDeserializer());
        SerializerRegistry.register(NamespacedKey.class, new NamespacedKeySerializer());
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
