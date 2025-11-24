package com.vcore.itemCore.ability;

import java.util.function.Function;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.event.Event;

@Getter
@AllArgsConstructor
public class AbilityCastEvent<T extends Event> {
    private Function<PlayerEvent, Boolean> consumer;
    private Class<T> eventUsed;
}
