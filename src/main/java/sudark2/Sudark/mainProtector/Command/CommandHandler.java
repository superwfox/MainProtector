package sudark2.Sudark.mainProtector.Command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import sudark2.Sudark.mainProtector.File.FileManager;
import sudark2.Sudark.mainProtector.File.XZCodec;

import java.util.*;

public class CommandHandler implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            sender.sendMessage("§7用法: /protect <add|remove|check>");
            return true;
        }

        String sub = args[0].toLowerCase();

        if (sub.equals("check")) {
            return handleCheck(sender);
        }

        if (sub.equals("add") || sub.equals("remove")) {
            if (!(sender instanceof Player)) {
                sender.sendMessage("§7该命令只能由玩家执行");
                return true;
            }
            Player player = (Player) sender;
            String worldName = player.getWorld().getName();
            if (!FileManager.isProtectedWorld(worldName)) {
                sender.sendMessage("§7只能在受支持的世界中操作");
                return true;
            }
            if (args.length < 7) {
                sender.sendMessage("§7用法: /protect " + sub + " <x1> <y1> <z1> <x2> <y2> <z2>");
                return true;
            }
            try {
                double x1 = Double.parseDouble(args[1]);
                double z1 = Double.parseDouble(args[3]);
                double x2 = Double.parseDouble(args[4]);
                double z2 = Double.parseDouble(args[6]);

                int cx1 = (int) Math.floor(x1) >> 4;
                int cz1 = (int) Math.floor(z1) >> 4;
                int cx2 = (int) Math.floor(x2) >> 4;
                int cz2 = (int) Math.floor(z2) >> 4;

                int minCx = Math.min(cx1, cx2), maxCx = Math.max(cx1, cx2);
                int minCz = Math.min(cz1, cz2), maxCz = Math.max(cz1, cz2);

                Set<Long> chunks = FileManager.getChunks(worldName);

                if (sub.equals("add")) {
                    int count = 0;
                    for (int cx = minCx; cx <= maxCx; cx++) {
                        for (int cz = minCz; cz <= maxCz; cz++) {
                            if (chunks.add(XZCodec.packXZ(cx, cz))) count++;
                        }
                    }
                    FileManager.save(worldName);
                    sender.sendMessage("§e已添加 " + count + " 个区块: " + formatRange(minCx, minCz, maxCx, maxCz));
                } else {
                    int count = 0;
                    boolean found = false;
                    for (int cx = minCx; cx <= maxCx; cx++) {
                        for (int cz = minCz; cz <= maxCz; cz++) {
                            long loc = XZCodec.packXZ(cx, cz);
                            if (chunks.contains(loc)) {
                                found = true;
                                chunks.remove(loc);
                                count++;
                            }
                        }
                    }
                    if (!found) {
                        sender.sendMessage("§7该区域内没有可删除的保护区块");
                    } else {
                        FileManager.save(worldName);
                        sender.sendMessage("§e已移除 " + count + " 个区块: " + formatRange(minCx, minCz, maxCx, maxCz));
                    }
                }
            } catch (NumberFormatException e) {
                sender.sendMessage("§7坐标格式错误");
            }
            return true;
        }

        sender.sendMessage("§7未知子命令: " + sub);
        return true;
    }

    private boolean handleCheck(CommandSender sender) {
        boolean hasAny = false;
        for (String worldName : FileManager.WORLDS) {
            Set<Long> chunks = FileManager.getChunks(worldName);
            if (chunks.isEmpty()) continue;
            hasAny = true;
            List<int[]> regions = mergeChunks(chunks);
            sender.sendMessage("§b" + worldName + " §f(" + regions.size() + " 个区域):");
            for (int[] r : regions) {
                sender.sendMessage("§7- " + formatRange(r[0], r[1], r[2], r[3]));
            }
        }
        if (!hasAny) {
            sender.sendMessage("§7当前没有受保护的区块");
        }
        return true;
    }

    private List<int[]> mergeChunks(Set<Long> chunks) {
        Set<Long> remaining = new HashSet<>(chunks);
        List<int[]> regions = new ArrayList<>();
        while (!remaining.isEmpty()) {
            Long first = remaining.iterator().next();
            int startX = XZCodec.unpackX(first), startZ = XZCodec.unpackZ(first);
            int minX = startX, maxX = startX, minZ = startZ, maxZ = startZ;
            while (remaining.contains(XZCodec.packXZ(maxX + 1, startZ))) maxX++;
            while (remaining.contains(XZCodec.packXZ(minX - 1, startZ))) minX--;
            boolean canExpand = true;
            while (canExpand) {
                for (int x = minX; x <= maxX; x++) {
                    if (!remaining.contains(XZCodec.packXZ(x, maxZ + 1))) { canExpand = false; break; }
                }
                if (canExpand) maxZ++;
            }
            canExpand = true;
            while (canExpand) {
                for (int x = minX; x <= maxX; x++) {
                    if (!remaining.contains(XZCodec.packXZ(x, minZ - 1))) { canExpand = false; break; }
                }
                if (canExpand) minZ--;
            }
            for (int x = minX; x <= maxX; x++) {
                for (int z = minZ; z <= maxZ; z++) {
                    remaining.remove(XZCodec.packXZ(x, z));
                }
            }
            regions.add(new int[]{minX, minZ, maxX, maxZ});
        }
        return regions;
    }

    private String formatRange(int cx1, int cz1, int cx2, int cz2) {
        String start = "[" + cx1 + "," + cz1 + "](" + (cx1 << 4) + "," + (cz1 << 4) + ")";
        if (cx1 == cx2 && cz1 == cz2) return start;
        String end = "[" + cx2 + "," + cz2 + "](" + (cx2 << 4) + "," + (cz2 << 4) + ")";
        return start + " - " + end;
    }
}
