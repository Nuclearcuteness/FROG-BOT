package p125O4;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;

/* renamed from: O4.Z1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3351Z1 {

    /* renamed from: a */
    public static final Set f12070a = AbstractC1130L.m2244W("moov", "trak", "mdia", "minf", "stbl");

    /* renamed from: b */
    public static final Set f12071b;

    /* renamed from: c */
    public static final LinkedHashSet f12072c;

    static {
        Set m2244W = AbstractC1130L.m2244W("avc1", "avc3");
        f12071b = m2244W;
        f12072c = AbstractC1130L.m2242U(m2244W, AbstractC1130L.m2244W("hvc1", "hev1", "av01", "vp09", "mp4v"));
    }

    /* renamed from: a */
    public static final boolean m5942a(byte[] bArr) {
        int i8;
        int i9;
        if (bArr.length >= 7 && (i8 = bArr[5] & 31) != 0) {
            int i10 = 6;
            int i11 = 0;
            while (true) {
                if (i11 < i8) {
                    Integer m5948g = m5948g(i10, bArr);
                    if (m5948g == null) {
                        break;
                    }
                    i10 += m5948g.intValue() + 2;
                    i11++;
                } else if (i10 < bArr.length && (i9 = bArr[i10] & 255) != 0) {
                    int i12 = i10 + 1;
                    for (int i13 = 0; i13 < i9; i13++) {
                        Integer m5948g2 = m5948g(i12, bArr);
                        if (m5948g2 != null) {
                            i12 += m5948g2.intValue() + 2;
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final int m5943b(int i8, byte[] bArr) {
        return (bArr[i8 + 3] & 255) | ((bArr[i8] & 255) << 24) | ((bArr[i8 + 1] & 255) << 16) | ((bArr[i8 + 2] & 255) << 8);
    }

    /* renamed from: c */
    public static final long m5944c(int i8, byte[] bArr) {
        return (m5943b(i8 + 4, bArr) & 4294967295L) | ((m5943b(i8, bArr) & 4294967295L) << 32);
    }

    /* renamed from: d */
    public static final byte[] m5945d(byte[] bArr, byte[] bArr2) {
        AbstractC5444k.m9028h(bArr, "sps");
        AbstractC5444k.m9028h(bArr2, "pps");
        if (bArr.length >= 4) {
            return AbstractC1145n.m2282p0(AbstractC1145n.m2282p0(AbstractC1145n.m2282p0(AbstractC1145n.m2282p0(new byte[]{1, bArr[1], bArr[2], bArr[3], -1, -31}, new byte[]{(byte) (bArr.length >> 8), (byte) bArr.length}), bArr), new byte[]{1, (byte) (bArr2.length >> 8), (byte) bArr2.length}), bArr2);
        }
        throw new IllegalArgumentException("An SPS shorter than its profile/level header cannot be described");
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c2, code lost:
    
        return null;
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final byte[] m5946e(FileChannel fileChannel, long j8, long j9, boolean z8) {
        byte[] m5950i;
        long j10;
        byte[] m5946e;
        long j11 = j8;
        while (true) {
            long j12 = 8 + j11;
            Long l8 = null;
            if (j12 > j9 || (m5950i = m5950i(fileChannel, j11, 8)) == null) {
                break;
            }
            long m5943b = m5943b(0, m5950i) & 4294967295L;
            if (m5943b == 1) {
                byte[] m5950i2 = m5950i(fileChannel, j12, 8);
                if (m5950i2 == null) {
                    break;
                }
                m5943b = m5944c(0, m5950i2);
                j10 = 16;
            } else {
                if (m5943b == 0) {
                    m5943b = j9 - j11;
                }
                j10 = 8;
            }
            if (m5943b < j10 || m5943b > j9 - j11) {
                break;
            }
            Charset charset = AbstractC7034a.f28353b;
            String str = new String(m5950i, 4, 4, charset);
            if (z8 && f12072c.contains(str)) {
                byte[] bytes = str.getBytes(charset);
                AbstractC5444k.m9027g(bytes, "getBytes(...)");
                return bytes;
            }
            if (z8 || !str.equals("avcC")) {
                if (f12070a.contains(str)) {
                    l8 = Long.valueOf(j10);
                } else if (str.equals("stsd")) {
                    l8 = Long.valueOf(j10 + 8);
                } else if (f12071b.contains(str)) {
                    l8 = Long.valueOf(j10 + 78);
                }
                if (l8 != null && (m5946e = m5946e(fileChannel, l8.longValue() + j11, j11 + m5943b, z8)) != null) {
                    return m5946e;
                }
                j11 += m5943b;
            } else {
                long j13 = m5943b - j10;
                if (j13 <= 1048576) {
                    return m5950i(fileChannel, j11 + j10, (int) j13);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
    
        return null;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C0911j m5947f(byte[] bArr, int i8, int i9, ArrayList arrayList) {
        int i10;
        while (true) {
            int i11 = i8 + 8;
            Integer num = null;
            if (i11 > i9) {
                break;
            }
            long m5943b = m5943b(i8, bArr) & 4294967295L;
            if (m5943b == 1) {
                m5943b = m5944c(i11, bArr);
                i10 = 16;
            } else {
                i10 = 8;
            }
            if (m5943b < i10) {
                break;
            }
            long j8 = i8 + m5943b;
            if (j8 > i9) {
                break;
            }
            String str = new String(bArr, i8 + 4, 4, AbstractC7034a.f28353b);
            if (str.equals("avcC")) {
                return new C0911j(Integer.valueOf(i8), Long.valueOf(m5943b));
            }
            if (f12070a.contains(str)) {
                num = Integer.valueOf(i10);
            } else if (str.equals("stsd")) {
                num = Integer.valueOf(i10 + 8);
            } else if (f12071b.contains(str)) {
                num = Integer.valueOf(i10 + 78);
            }
            if (num != null) {
                arrayList.add(new C0911j(Integer.valueOf(i8), Long.valueOf(m5943b)));
                C0911j m5947f = m5947f(bArr, num.intValue() + i8, (int) j8, arrayList);
                if (m5947f != null) {
                    return m5947f;
                }
                arrayList.remove(AbstractC1148q.m2344g0(arrayList));
            }
            i8 += (int) m5943b;
        }
    }

    /* renamed from: g */
    public static final Integer m5948g(int i8, byte[] bArr) {
        int i9 = i8 + 2;
        if (i9 > bArr.length) {
            return null;
        }
        int i10 = (bArr[i8 + 1] & 255) | ((bArr[i8] & 255) << 8);
        Integer valueOf = Integer.valueOf(i10);
        if (i10 <= 0 || i9 + i10 > bArr.length) {
            return null;
        }
        return valueOf;
    }

    /* renamed from: h */
    public static final Integer m5949h(FileChannel fileChannel, long j8, byte[] bArr) {
        int read;
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        while (wrap.hasRemaining() && (read = fileChannel.read(wrap, j8)) > 0) {
            j8 += read;
        }
        int position = wrap.position();
        Integer valueOf = Integer.valueOf(position);
        if (position > 0) {
            return valueOf;
        }
        return null;
    }

    /* renamed from: i */
    public static final byte[] m5950i(FileChannel fileChannel, long j8, int i8) {
        ByteBuffer allocate = ByteBuffer.allocate(i8);
        while (allocate.hasRemaining()) {
            int read = fileChannel.read(allocate, j8);
            if (read <= 0) {
                return null;
            }
            j8 += read;
        }
        return allocate.array();
    }

    /* renamed from: j */
    public static final byte[] m5951j(Context context, Uri uri) {
        Object m7903z;
        try {
            ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            if (openFileDescriptor != null) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
                    try {
                        FileChannel channel = fileInputStream.getChannel();
                        AbstractC5444k.m9027g(channel, "getChannel(...)");
                        m7903z = m5946e(channel, 0L, fileInputStream.getChannel().size(), false);
                        fileInputStream.close();
                        openFileDescriptor.close();
                    } finally {
                    }
                } finally {
                }
            } else {
                m7903z = null;
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return (byte[]) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* renamed from: k */
    public static final byte[] m5952k(File file) {
        Object m7903z;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                AbstractC5444k.m9027g(channel, "getChannel(...)");
                m7903z = m5946e(channel, 0L, randomAccessFile.length(), false);
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        return (byte[]) m7903z;
    }

    /* renamed from: l */
    public static final String m5953l(File file) {
        Object m7903z;
        AbstractC5444k.m9028h(file, "file");
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                AbstractC5444k.m9027g(channel, "getChannel(...)");
                byte[] m5946e = m5946e(channel, 0L, randomAccessFile.length(), true);
                m7903z = m5946e != null ? new String(m5946e, AbstractC7034a.f28353b) : null;
                randomAccessFile.close();
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        return (String) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* renamed from: m */
    public static final Integer m5954m(File file, byte[] bArr, byte[] bArr2) {
        Object m7903z;
        Integer m5949h;
        AbstractC5444k.m9028h(file, "file");
        AbstractC5444k.m9028h(bArr, "sps");
        AbstractC5444k.m9028h(bArr2, "pps");
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                byte[] copyOf = Arrays.copyOf(bArr2, bArr2.length - 1);
                AbstractC5444k.m9027g(copyOf, "copyOf(...)");
                byte[] m2282p0 = AbstractC1145n.m2282p0(new byte[]{0, 0, (byte) (copyOf.length >> 8), (byte) copyOf.length}, copyOf);
                byte[] bArr3 = new byte[1048576];
                long j8 = 0;
                int i8 = 0;
                while (j8 < channel.size() && (m5949h = m5949h(channel, j8, bArr3)) != null) {
                    int intValue = m5949h.intValue();
                    int i9 = 0;
                    while (m2282p0.length + i9 <= intValue) {
                        int length = m2282p0.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                byte[] bArr4 = bArr3;
                                long j9 = i9 + j8 + 4;
                                randomAccessFile.seek(j9);
                                if ((randomAccessFile.read() & 31) == 8) {
                                    randomAccessFile.seek(j9);
                                    randomAccessFile.write(12);
                                    i8++;
                                }
                                i9 += m2282p0.length;
                                bArr3 = bArr4;
                            } else {
                                if (bArr3[i9 + i10] != m2282p0[i10]) {
                                    i9++;
                                    break;
                                }
                                i10++;
                            }
                        }
                    }
                    byte[] bArr5 = bArr3;
                    int length2 = intValue - m2282p0.length;
                    if (length2 < 1) {
                        length2 = 1;
                    }
                    j8 += length2;
                    bArr3 = bArr5;
                }
                randomAccessFile.close();
                m7903z = Integer.valueOf(i8);
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        return (Integer) m7903z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0033, code lost:
    
        r2 = null;
        r17 = 24;
        r18 = 16;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean m5955n(File file, byte[] bArr) {
        Object obj;
        char c6;
        char c8;
        C0911j c0911j;
        ArrayList arrayList;
        C0911j m5947f;
        boolean z8 = false;
        z8 = false;
        z8 = false;
        int i8 = 0;
        z8 = false;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                AbstractC5444k.m9025e(channel);
                byte[] bArr2 = new byte[16];
                long j8 = 0;
                while (true) {
                    if (8 + j8 > channel.size()) {
                        c6 = 24;
                        c8 = 16;
                        c0911j = null;
                        break;
                    }
                    if (m5949h(channel, j8, bArr2) == null) {
                        break;
                    }
                    long m5943b = m5943b(0, bArr2) & 4294967295L;
                    if (m5943b == 1) {
                        m5943b = m5944c(8, bArr2);
                    }
                    if (m5943b < 8) {
                        break;
                    }
                    c6 = 24;
                    c8 = 16;
                    if (new String(bArr2, 4, 4, AbstractC7034a.f28353b).equals("moov")) {
                        c0911j = new C0911j(Long.valueOf(j8), Long.valueOf(m5943b));
                        break;
                    }
                    j8 += m5943b;
                }
                if (c0911j != null) {
                    Object obj2 = c0911j.f3269n;
                    Object obj3 = c0911j.f3268m;
                    if (((Number) obj3).longValue() + ((Number) obj2).longValue() == channel.size()) {
                        int longValue = (int) ((Number) obj2).longValue();
                        byte[] bArr3 = new byte[longValue];
                        if (m5949h(channel, ((Number) obj3).longValue(), bArr3) != null && (m5947f = m5947f(bArr3, 8, longValue, (arrayList = new ArrayList()))) != null) {
                            Object obj4 = m5947f.f3268m;
                            Object obj5 = m5947f.f3269n;
                            int length = bArr.length + 8;
                            byte[] m2282p0 = AbstractC1145n.m2282p0(new byte[]{(byte) (length >> 24), (byte) (length >> 16), (byte) (length >> 8), (byte) length, 97, 118, 99, 67}, bArr);
                            int length2 = m2282p0.length - ((int) ((Number) obj5).longValue());
                            byte[] m2282p02 = AbstractC1145n.m2282p0(AbstractC1145n.m2282p0(AbstractC1145n.m2271e0(bArr3, 0, ((Number) obj4).intValue()), m2282p0), AbstractC1145n.m2271e0(bArr3, ((Number) obj4).intValue() + ((int) ((Number) obj5).longValue()), longValue));
                            ArrayList m2318d1 = AbstractC1147p.m2318d1(arrayList, new C0911j(0, obj2));
                            int size = m2318d1.size();
                            while (i8 < size) {
                                Object obj6 = m2318d1.get(i8);
                                i8++;
                                C0911j c0911j2 = (C0911j) obj6;
                                int intValue = ((Number) c0911j2.f3268m).intValue();
                                long longValue2 = ((Number) c0911j2.f3269n).longValue() + length2;
                                m2282p02[intValue] = (byte) (longValue2 >> c6);
                                m2282p02[intValue + 1] = (byte) (longValue2 >> c8);
                                m2282p02[intValue + 2] = (byte) (longValue2 >> 8);
                                m2282p02[intValue + 3] = (byte) longValue2;
                            }
                            randomAccessFile.seek(((Number) obj3).longValue());
                            randomAccessFile.write(m2282p02);
                            randomAccessFile.setLength(((Number) obj3).longValue() + m2282p02.length);
                            z8 = true;
                        }
                    }
                }
                randomAccessFile.close();
                obj = Boolean.valueOf(z8);
            } finally {
            }
        } catch (Throwable th) {
            obj = AbstractC4759u.m7903z(th);
        }
        Boolean bool = Boolean.FALSE;
        boolean z9 = obj instanceof C0913l;
        Object obj7 = obj;
        if (z9) {
            obj7 = bool;
        }
        return ((Boolean) obj7).booleanValue();
    }
}
