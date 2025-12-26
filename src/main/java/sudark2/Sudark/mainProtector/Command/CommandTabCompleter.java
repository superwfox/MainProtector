package sudark2.Sudark.mainProtector.Command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CommandTabCompleter implements TabCompleter {
    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        if (args.length == 1) {
            return filterStartsWith(Arrays.asList("add", "remove", "check"), args[0]);
        }

        String sub = args[0].toLowerCase();
        if ((sub.equals("add") || sub.equals("remove")) && args.length >= 2 && args.length <= 7) {
            if (sender instanceof Player) {
                Player p = (Player) sender;
                int idx = args.length - 1;
                if (idx == 1 || idx == 4) return List.of(String.valueOf((int) p.getLocation().getX()));
                if (idx == 2 || idx == 5) return List.of(String.valueOf((int) p.getLocation().getY()));
                if (idx == 3 || idx == 6) return List.of(String.valueOf((int) p.getLocation().getZ()));
            }
            return List.of("0");
        }

        return List.of();
    }

    private List<String> filterStartsWith(List<String> options, String prefix) {
        List<String> result = new ArrayList<>();
        for (String opt : options) {
            if (opt.toLowerCase().startsWith(prefix.toLowerCase())) {
                result.add(opt);
            }
        }
        return result;
    }
}
