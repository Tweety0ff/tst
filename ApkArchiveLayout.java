package com.defract;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
final class ApkArchiveLayout {
    private static final int CENTRAL_SIZE = 46;
    private static final int END_SIZE = 22;
    private static final int LOCAL_SIZE = 30;
    private static final int MAX_DIRECTORY = 8388608;
    private static final byte[] SIGNING_MAGIC = "APK Sig Block 42".getBytes(StandardCharsets.US_ASCII);
    private static final long ZIP64_VALUE = 4294967295L;

    enum Result {
        ACCEPTED,
        REJECTED,
        UNAVAILABLE
    }

    private static final class Entry {
        final long end;
        final long start;

        Entry(long j, long j2) {
            this.start = j;
            this.end = j2;
        }
    }

    private ApkArchiveLayout() {
    }

    static Result inspect(FileChannel fileChannel, long j) throws IOException {
        if (j < 22) {
            return Result.REJECTED;
        }
        if (j > 4294967295L) {
            return Result.UNAVAILABLE;
        }
        int iMin = (int) Math.min(j, 65557L);
        long j2 = j - ((long) iMin);
        ByteBuffer byteBuffer = read(fileChannel, ByteBuffer.allocate(iMin), j2, iMin);
        int i = -1;
        for (int i2 = iMin - 22; i2 >= 0; i2--) {
            if (byteBuffer.getInt(i2) == 101010256 && u16(byteBuffer, i2 + 20) == (iMin - i2) - 22) {
                if (i >= 0) {
                    return Result.REJECTED;
                }
                i = i2;
            }
        }
        if (i < 0) {
            return Result.REJECTED;
        }
        int iU16 = u16(byteBuffer, i + 10);
        long jU32 = u32(byteBuffer, i + 12);
        long jU33 = u32(byteBuffer, i + 16);
        if (byteBuffer.getInt(i + 4) != 0 || u16(byteBuffer, i + 8) != iU16 || iU16 == 65535 || jU32 == 4294967295L || jU33 == 4294967295L || jU32 > 8388608) {
            return Result.UNAVAILABLE;
        }
        if (iU16 == 0 || jU32 < ((long) iU16) * 46 || jU33 + jU32 != j2 + ((long) i)) {
            return Result.REJECTED;
        }
        long jEntriesEnd = entriesEnd(fileChannel, jU33);
        if (jEntriesEnd < 0) {
            return Result.REJECTED;
        }
        int i3 = (int) jU32;
        return inspectEntries(fileChannel, read(fileChannel, ByteBuffer.allocate(i3), jU33, i3), iU16, jEntriesEnd);
    }

    private static Result inspectEntries(FileChannel fileChannel, ByteBuffer byteBuffer, int i, long j) throws IOException {
        long j2;
        HashSet hashSet = new HashSet();
        ArrayList<Entry> arrayList = new ArrayList(i);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(65565);
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            if (byteBuffer.limit() - i2 < CENTRAL_SIZE || byteBuffer.getInt(i2) != 33639248) {
                return Result.REJECTED;
            }
            int iU16 = u16(byteBuffer, i2 + 28);
            int i4 = i2 + CENTRAL_SIZE;
            int iU17 = i4 + iU16 + u16(byteBuffer, i2 + 30) + u16(byteBuffer, i2 + 32);
            int iU18 = u16(byteBuffer, i2 + 8);
            int iU19 = u16(byteBuffer, i2 + 10);
            long jU32 = u32(byteBuffer, i2 + 20);
            long jU33 = u32(byteBuffer, i2 + 24);
            long jU34 = u32(byteBuffer, i2 + 42);
            if (iU17 > byteBuffer.limit() || iU16 == 0 || (iU18 & 1) != 0) {
                return Result.REJECTED;
            }
            if (u16(byteBuffer, i2 + 34) != 0 || jU32 == 4294967295L || jU33 == 4294967295L || jU34 == 4294967295L) {
                return Result.UNAVAILABLE;
            }
            int i5 = i2;
            String str = new String(byteBuffer.array(), i4, iU16, StandardCharsets.ISO_8859_1);
            if (str.indexOf(0) >= 0 || !hashSet.add(str)) {
                return Result.REJECTED;
            }
            long j3 = jU34 + 30 + ((long) iU16);
            if (j3 > j) {
                return Result.REJECTED;
            }
            read(fileChannel, byteBufferAllocate, jU34, iU16 + 30);
            if (byteBufferAllocate.getInt(0) != 67324752 || u16(byteBufferAllocate, 26) != iU16 || u16(byteBufferAllocate, 6) != iU18 || u16(byteBufferAllocate, 8) != iU19) {
                return Result.REJECTED;
            }
            int i6 = 0;
            while (i6 < iU16) {
                int i7 = iU16;
                if (byteBufferAllocate.get(i6 + 30) != byteBuffer.get(i4 + i6)) {
                    return Result.REJECTED;
                }
                i6++;
                iU16 = i7;
            }
            long jU35 = u32(byteBufferAllocate, 18);
            long jU36 = u32(byteBufferAllocate, 22);
            if (jU35 == 4294967295L || jU36 == 4294967295L) {
                return Result.UNAVAILABLE;
            }
            if (iU19 == 0 && jU32 != jU33) {
                return Result.REJECTED;
            }
            long jU16 = j3 + ((long) u16(byteBufferAllocate, 28)) + jU32;
            if (jU16 > j) {
                return Result.REJECTED;
            }
            if ((iU18 & 8) != 0) {
                long jDescriptorEnd = descriptorEnd(fileChannel, byteBufferAllocate, byteBuffer, i5, jU16, j);
                if (jDescriptorEnd < 0) {
                    return Result.REJECTED;
                }
                j2 = jDescriptorEnd;
            } else {
                j2 = jU16;
                if (byteBufferAllocate.getInt(14) != byteBuffer.getInt(i5 + 16) || jU35 != jU32 || jU36 != jU33) {
                    return Result.REJECTED;
                }
            }
            arrayList.add(new Entry(jU34, j2));
            i3++;
            i2 = iU17;
        }
        if (i2 != byteBuffer.limit() || !hashSet.contains("AndroidManifest.xml")) {
            return Result.REJECTED;
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.defract.ApkArchiveLayout.0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ApkArchiveLayout.lambda$inspectEntries$0((Entry) obj, (Entry) obj2);
            }
        });
        long j4 = 0;
        for (Entry entry : arrayList) {
            if (entry.start < j4) {
                return Result.REJECTED;
            }
            j4 = entry.end;
        }
        return Result.ACCEPTED;
    }

    static /* synthetic */ int lambda$inspectEntries$0(Entry entry, Entry entry2) {
        return Long.compare(entry.start, entry2.start);
    }

    private static long descriptorEnd(FileChannel fileChannel, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i, long j, long j2) throws IOException {
        int iMin = (int) Math.min(16L, j2 - j);
        if (iMin < 12) {
            return -1L;
        }
        read(fileChannel, byteBuffer, j, iMin);
        if (iMin == 16 && byteBuffer.getInt(0) == 134695760 && descriptorMatches(byteBuffer, 4, byteBuffer2, i)) {
            return j + 16;
        }
        if (descriptorMatches(byteBuffer, 0, byteBuffer2, i)) {
            return j + 12;
        }
        return -1L;
    }

    private static boolean descriptorMatches(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2) {
        return byteBuffer.getInt(i) == byteBuffer2.getInt(i2 + 16) && byteBuffer.getInt(i + 4) == byteBuffer2.getInt(i2 + 20) && byteBuffer.getInt(i + 8) == byteBuffer2.getInt(i2 + 24);
    }

    private static long entriesEnd(FileChannel fileChannel, long j) throws IOException {
        if (j >= 24) {
            ByteBuffer byteBuffer = read(fileChannel, ByteBuffer.allocate(24), j - 24, 24);
            int i = 0;
            while (true) {
                byte[] bArr = SIGNING_MAGIC;
                if (i < bArr.length) {
                    if (byteBuffer.get(i + 8) == bArr[i]) {
                        i++;
                    }
                } else {
                    long j2 = byteBuffer.getLong(0);
                    if (j2 >= 24) {
                        long j3 = j - 8;
                        if (j2 <= j3) {
                            long j4 = j3 - j2;
                            read(fileChannel, byteBuffer, j4, 8);
                            if (byteBuffer.getLong(0) == j2) {
                                return j4;
                            }
                        }
                    }
                    return -1L;
                }
            }
        }
        return j;
    }

    private static int u16(ByteBuffer byteBuffer, int i) {
        return byteBuffer.getShort(i) & 65535;
    }

    private static long u32(ByteBuffer byteBuffer, int i) {
        return ((long) byteBuffer.getInt(i)) & 4294967295L;
    }

    private static ByteBuffer read(FileChannel fileChannel, ByteBuffer byteBuffer, long j, int i) throws IOException {
        byteBuffer.clear();
        byteBuffer.limit(i);
        while (byteBuffer.hasRemaining()) {
            int i2 = fileChannel.read(byteBuffer, j);
            if (i2 <= 0) {
                throw new IOException("APK header became unreadable");
            }
            j += (long) i2;
        }
        byteBuffer.flip();
        return byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }
}
