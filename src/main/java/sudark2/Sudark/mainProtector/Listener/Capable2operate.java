package sudark2.Sudark.mainProtector;

import org.bukkit.Chunk;
import org.bukkit.entity.Player;
import sudark2.Sudark.mainProtector.File.XZCodec;

import static sudark2.Sudark.mainProtector.File.FileManager.chunkLocs;
import static sudark2.Sudark.mainProtector.MainProtector.worldName;

public class Capable2operate {

    public static boolean checkOrNot(Chunk chunk, Player pl) {
        return chunk.getWorld().getName().equals(worldName) && containsChunk(chunk);
    }

    public static boolean containsChunk(Chunk chunk) {
        int cx = chunk.getX();
        int cz = chunk.getZ();
        long chunkLoc = XZCodec.packXZ(cx, cz);
        if (chunkLocs.contains(chunkLoc)) return true;
        return false;
    }
}
