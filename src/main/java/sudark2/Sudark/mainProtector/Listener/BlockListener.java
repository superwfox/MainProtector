package sudark2.Sudark.mainProtector.Listener;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.*;
import org.bukkit.event.entity.CreatureSpawnEvent;
import org.bukkit.event.entity.EntityChangeBlockEvent;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;

public class BlockListener implements Listener {

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onBreak(BlockBreakEvent e) {
        if (e.getPlayer().isOp()) return;
        if (Capable2operate.checkOrNot(e.getBlock().getChunk(), e.getPlayer())) {
            e.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onEntityExplode(EntityExplodeEvent e) {
        e.blockList().removeIf(b -> Capable2operate.containsChunk(b.getChunk()));
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onEntityChangeBlock(EntityChangeBlockEvent e) {
        if (e.getEntity() instanceof Player && e.getEntity().isOp()) return;
        if (Capable2operate.containsChunk(e.getBlock().getChunk())) {
            e.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onBlockExplode(BlockExplodeEvent e) {
        e.blockList().removeIf(b -> Capable2operate.containsChunk(b.getChunk()));
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onBurn(BlockBurnEvent e) {
        if (Capable2operate.containsChunk(e.getBlock().getChunk())) {
            e.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onDecay(LeavesDecayEvent e) {
        if (Capable2operate.containsChunk(e.getBlock().getChunk())) {
            e.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onFade(BlockFadeEvent e) {
        if (Capable2operate.containsChunk(e.getBlock().getChunk())) {
            e.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onFromTo(BlockFromToEvent e) {
        if (Capable2operate.containsChunk(e.getToBlock().getChunk())) {
            e.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onPlace(BlockPlaceEvent e) {
        if (e.getPlayer().isOp()) return;
        if (Capable2operate.checkOrNot(e.getBlock().getChunk(), e.getPlayer())) {
            e.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onIgnite(BlockIgniteEvent e) {
        Player p = e.getPlayer();
        if (p != null && p.isOp()) return;
        if (Capable2operate.containsChunk(e.getBlock().getChunk())) {
            e.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onCreatureSpawn(CreatureSpawnEvent e) {
        if (e.getSpawnReason() != CreatureSpawnEvent.SpawnReason.NATURAL) {
            Player p = e.getEntity().getWorld().getNearbyEntities(e.getLocation(), 5, 5, 5).stream()
                    .filter(entity -> entity instanceof Player)
                    .map(entity -> (Player) entity)
                    .findFirst().orElse(null);
            if (p != null && p.isOp()) return;
        }
        if (e.getEntity() instanceof LivingEntity) {
            if (Capable2operate.containsChunk(e.getLocation().getChunk())) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onBucketFill(PlayerBucketFillEvent e) {
        if (e.getPlayer().isOp()) return;
        if (Capable2operate.checkOrNot(e.getBlock().getChunk(), e.getPlayer())) {
            e.setCancelled(true);
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.HIGHEST)
    public void onBucketEmpty(PlayerBucketEmptyEvent e) {
        if (e.getPlayer().isOp()) return;
        if (Capable2operate.checkOrNot(e.getBlock().getChunk(), e.getPlayer())) {
            e.setCancelled(true);
        }
    }
}
