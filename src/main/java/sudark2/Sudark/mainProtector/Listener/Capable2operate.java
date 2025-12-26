package sudark2.Sudark.mainProtector.Listener;

import org.bukkit.Chunk;
import org.bukkit.entity.Player;
import sudark2.Sudark.mainProtector.File.FileManager;
import sudark2.Sudark.mainProtector.File.XZCodec;

public class Capable2operate {

    public static boolean checkOrNot(Chunk chunk, Player pl) {
        String worldName = chunk.getWorld().getName();
        return FileManager.isProtectedWorld(worldName) && containsChunk(chunk);
    }

    public static boolean containsChunk(Chunk chunk) {
        String worldName = chunk.getWorld().getName();
        if (!FileManager.isProtectedWorld(worldName)) return false;
        long chunkLoc = XZCodec.packXZ(chunk.getX(), chunk.getZ());
        return FileManager.getChunks(worldName).contains(chunkLoc);
    }
}
