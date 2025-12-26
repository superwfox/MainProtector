package sudark2.Sudark.mainProtector.File;

import org.bukkit.plugin.java.JavaPlugin;

import java.io.*;
import java.util.*;

public class FileManager {

    public static final String MAIN_WORLD = "world";
    public static final String CITY_WORLD = "City-World";
    public static final List<String> WORLDS = Arrays.asList(MAIN_WORLD, CITY_WORLD);

    private static final Map<String, Set<Long>> worldChunks = new HashMap<>();
    private static File dataFolder;

    public static void init(JavaPlugin plugin) {
        dataFolder = plugin.getDataFolder();
        if (!dataFolder.exists()) dataFolder.mkdirs();
        for (String world : WORLDS) {
            worldChunks.put(world, new HashSet<>());
            load(world);
        }
    }

    public static Set<Long> getChunks(String worldName) {
        return worldChunks.getOrDefault(worldName, Collections.emptySet());
    }

    public static boolean isProtectedWorld(String worldName) {
        return WORLDS.contains(worldName);
    }

    private static File getDataFile(String worldName) {
        return new File(dataFolder, worldName + ".data");
    }

    public static void load(String worldName) {
        Set<Long> chunks = worldChunks.get(worldName);
        if (chunks == null) return;
        chunks.clear();
        File file = getDataFile(worldName);
        if (!file.exists()) return;
        try (DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(file)))) {
            while (dis.available() > 0) {
                chunks.add(dis.readLong());
            }
        } catch (IOException ignored) {}
    }

    public static void save(String worldName) {
        Set<Long> chunks = worldChunks.get(worldName);
        if (chunks == null) return;
        File file = getDataFile(worldName);
        try (DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file)))) {
            for (Long loc : chunks) {
                dos.writeLong(loc);
            }
        } catch (IOException ignored) {}
    }
}
