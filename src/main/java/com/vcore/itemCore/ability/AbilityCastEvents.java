package com.vcore.itemCore.ability;

import lombok.AllArgsConstructor;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;

@AllArgsConstructor
public class AbilityCastEvents {
    public static AbilityCastEvent<PlayerInteractEvent> LEFT_CLICK = new AbilityCastEvent<>(event -> {
        if (event.getPlayerInteractEvent() == null) return false;
        Action action = event.getPlayerInteractEvent().getAction();
        return action.isLeftClick();
    }, PlayerInteractEvent.class);
    public static AbilityCastEvent<PlayerInteractEvent> RIGHT_CLICK = new AbilityCastEvent<>(event -> {
        if (event.getPlayerInteractEvent() == null) return false;
        Action action = event.getPlayerInteractEvent().getAction();
        return action.isRightClick();
    }, PlayerInteractEvent.class);
    public static AbilityCastEvent<PlayerInteractEvent> SNEAK_LEFT_CLICK = new AbilityCastEvent<>(event -> {
        if (event.getPlayerInteractEvent() == null) return false;
        Action action = event.getPlayerInteractEvent().getAction();
        return event.getPlayerInteractEvent().getPlayer().isSneaking() && action.isLeftClick();
    }, PlayerInteractEvent.class);
    public static AbilityCastEvent<PlayerInteractEvent> SNEAK_RIGHT_CLICK = new AbilityCastEvent<>(event -> {
        if (event.getPlayerInteractEvent() == null) return false;
        Action action = event.getPlayerInteractEvent().getAction();
        return event.getPlayerInteractEvent().getPlayer().isSneaking() && action.isRightClick();
    }, PlayerInteractEvent.class);
    public static AbilityCastEvent<PlayerItemConsumeEvent> EAT = new AbilityCastEvent<>(event -> {
        return event.getPlayerItemConsumeEvent() != null;
    }, PlayerItemConsumeEvent.class);
    public static AbilityCastEvent<EntityShootBowEvent> SHOOT_BOW = new AbilityCastEvent<>(event -> {
        return event.getEntityShootBowEvent() != null;
    }, EntityShootBowEvent.class);
    public static AbilityCastEvent<ProjectileLaunchEvent> PROJECTILE_LAUNCH = new AbilityCastEvent<>(event -> {
        return event.getProjectileLaunchEvent() != null;
    }, ProjectileLaunchEvent.class);
    public static AbilityCastEvent<ProjectileHitEvent> PROJECTILE_HIT = new AbilityCastEvent<>(event -> {
        return event.getProjectileHitEvent() != null;
    }, ProjectileHitEvent.class);
}
