package com.vcore.itemCore.player;

import com.vcore.itemCore.ability.CustomAbility;
import com.vcore.itemCore.ability.PlayerEvent;
import com.vcore.itemCore.item.CustomItem;
import com.vcore.itemCore.ItemCore;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

public class PlayerEventListener implements Listener {
    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        ItemStack inHand = event.getPlayer().getInventory().getItemInMainHand();
        ItemCore.getPlugin(ItemCore.class).getLogger().warning("Test");

        if (!CustomItem.isCustomItem(inHand)) {
            ItemCore.getPlugin(ItemCore.class).getLogger().warning("Custom Item is not found!");
            return;
        }

        CustomItem from = CustomItem.from(inHand);
        if (from == null) return;
        ItemCore.getPlugin(ItemCore.class).getLogger().warning(from.toString());
        for (CustomAbility ability : from.getAbilities()) {
            if (!ability.getCastEvent().getConsumer().apply(new PlayerEvent(null, null, event, null, null))) return;
            ability.getAbilityFunction().accept(event.getPlayer());
        }
    }

}