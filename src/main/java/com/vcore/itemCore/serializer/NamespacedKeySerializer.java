package com.vcore.itemCore.serializer;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import org.bukkit.NamespacedKey;

import java.lang.reflect.Type;

public class NamespacedKeySerializer implements JsonSerializer<NamespacedKey> {
    @Override
    public JsonElement serialize(NamespacedKey namespacedKey, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("namespacedKey", namespacedKey.toString());
        return jsonObject;
    }
}
