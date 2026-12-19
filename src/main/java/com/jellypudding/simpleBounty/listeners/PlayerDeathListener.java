package com.jellypudding.simpleBounty.listeners;

import com.jellypudding.simpleBounty.SimpleBounty;
import com.jellypudding.simpleBounty.model.Bounty;
import com.jellypudding.simpleBounty.utils.MessageUtil;
import com.jellypudding.simpleBounty.utils.PlayerUtil;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.List;

public class PlayerDeathListener implements Listener {

    private final SimpleBounty plugin;

    public PlayerDeathListener(SimpleBounty plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        Player killer = victim.getKiller();
        if (killer == null) return;
        if (killer.getUniqueId().equals(victim.getUniqueId())) return;

        List<Bounty> claimedBounties = plugin.getBountyManager().claimAll(victim.getUniqueId(), killer);
        if (claimedBounties.isEmpty()) return;

        Component victimName = PlayerUtil.getPlayerDisplayName(victim.getName(), victim.getUniqueId());
        killer.sendMessage(MessageUtil.prefix()
                .append(Component.text("You claimed ", NamedTextColor.GREEN))
                .append(MessageUtil.countComponent(claimedBounties.size(), NamedTextColor.YELLOW, NamedTextColor.GREEN,
                        "bounty", "bounties"))
                .append(Component.text(" on ", NamedTextColor.GREEN))
                .append(victimName)
                .append(Component.text("!", NamedTextColor.GREEN)));
    }
}
