package sudark2.Sudark.mainProtector.File;

public final class XZCodec {
    private XZCodec() {}

    /** 把 (x,z) 打包成 long：高 32 位是 x，低 32 位是 z */
    public static long packXZ(int x, int z) {
        return (((long) x) << 32) | (z & 0xFFFF_FFFFL);
    }

    /** 从 long 取回 x */
    public static int unpackX(long key) {
        return (int) (key >> 32);
    }

    /** 从 long 取回 z */
    public static int unpackZ(long key) {
        return (int) key;
    }
}
