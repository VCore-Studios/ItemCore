package com.vcore.itemCore.serializer;

import com.google.gson.*;
import org.bukkit.NamespacedKey;

import java.lang.reflect.Type;

public class NamespacedKeyDeserializer implements JsonDeserializer<NamespacedKey> {
    @Override
    public NamespacedKey deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        return NamespacedKey.fromString(jsonObject.get("namespacedKey").getAsString());
    }
}
