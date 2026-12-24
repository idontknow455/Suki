package support;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public final class Support_86d7ec {
    public final ByteBuffer f6rOkeW;
    public final long whjgU;

    public Support_86d7ec(File file) throws IOException {
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long length = randomAccessFile.length();
            if (20 > length || length >= 134217729) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            ByteBuffer byteBufferOrder = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length()).order(ByteOrder.LITTLE_ENDIAN);
            randomAccessFile.close();
            this.f6rOkeW = byteBufferOrder;
            if (byteBufferOrder.getInt(0) != 1262899249 || byteBufferOrder.getInt(4) != 48000) {
                NetworkCallback_dd8298.wZgCypW("Failed requirement.");
                throw null;
            }
            long j = byteBufferOrder.getLong(8);
            this.whjgU = j;
            if (j <= 0 || (j * 4) + 16 != byteBufferOrder.limit()) {
                NetworkCallback_dd8298.wZgCypW("Failed requirement.");
                throw null;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                SupportA05t2pmh_bd99de.DeqBrqJkz(randomAccessFile, th);
                throw th2;
            }
        }
    }
}
