package com.vcore.itemCore.ability;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.jetbrains.annotations.Nullable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlayerEvent {
    @Nullable
    private ProjectileHitEvent projectileHitEvent;
    @Nullable
    private ProjectileLaunchEvent projectileLaunchEvent;
    @Nullable
    private PlayerInteractEvent playerInteractEvent;
    @Nullable
    private PlayerItemConsumeEvent playerItemConsumeEvent;
    @Nullable
    private EntityShootBowEvent entityShootBowEvent;
}
