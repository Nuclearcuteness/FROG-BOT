package p046F2;

import android.os.SystemClock;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import p349o.AbstractC10303E;

/* renamed from: F2.b */
/* loaded from: classes3.dex */
public abstract class AbstractC1061b {

    /* renamed from: a */
    public static final Object f3741a = new Object();

    /* renamed from: b */
    public static final Object f3742b = new Object();

    /* renamed from: c */
    public static boolean f3743c;

    /* renamed from: d */
    public static long f3744d;

    /* renamed from: a */
    public static long m2141a() {
        SocketTimeoutException socketTimeoutException;
        char c6;
        byte[] bArr;
        DatagramSocket datagramSocket = new DatagramSocket();
        try {
            synchronized (f3742b) {
            }
            datagramSocket.setSoTimeout(1000);
            m2143c();
            InetAddress[] allByName = InetAddress.getAllByName("time.android.com");
            int length = allByName.length;
            byte b8 = 0;
            SocketTimeoutException socketTimeoutException2 = null;
            int i8 = 0;
            int i9 = 0;
            while (i8 < length) {
                byte[] bArr2 = new byte[48];
                DatagramPacket datagramPacket = new DatagramPacket(bArr2, 48, allByName[i8], 123);
                bArr2[b8] = 27;
                long currentTimeMillis = System.currentTimeMillis();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (currentTimeMillis == 0) {
                    Arrays.fill(bArr2, 40, 48, b8);
                    socketTimeoutException = socketTimeoutException2;
                    bArr = bArr2;
                    c6 = 0;
                } else {
                    long j8 = currentTimeMillis / 1000;
                    Long.signum(j8);
                    long j9 = currentTimeMillis - (j8 * 1000);
                    socketTimeoutException = socketTimeoutException2;
                    c6 = 0;
                    long j10 = j8 + 2208988800L;
                    bArr = bArr2;
                    bArr[40] = (byte) (j10 >> 24);
                    bArr[41] = (byte) (j10 >> 16);
                    bArr[42] = (byte) (j10 >> 8);
                    bArr[43] = (byte) j10;
                    long j11 = (j9 * 4294967296L) / 1000;
                    bArr[44] = (byte) (j11 >> 24);
                    bArr[45] = (byte) (j11 >> 16);
                    bArr[46] = (byte) (j11 >> 8);
                    bArr[47] = (byte) (Math.random() * 255.0d);
                }
                datagramSocket.send(datagramPacket);
                byte[] bArr3 = bArr;
                try {
                    datagramSocket.receive(new DatagramPacket(bArr3, 48));
                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                    long j12 = (elapsedRealtime2 - elapsedRealtime) + currentTimeMillis;
                    byte b9 = bArr3[c6];
                    int i10 = bArr3[1] & 255;
                    long m2145e = m2145e(24, bArr3);
                    long m2145e2 = m2145e(32, bArr3);
                    long m2145e3 = m2145e(40, bArr3);
                    m2142b((byte) ((b9 >> 6) & 3), (byte) (b9 & 7), i10, m2145e3);
                    long j13 = (j12 + (((m2145e3 - j12) + (m2145e2 - m2145e)) / 2)) - elapsedRealtime2;
                    datagramSocket.close();
                    return j13;
                } catch (SocketTimeoutException e3) {
                    if (socketTimeoutException == null) {
                        socketTimeoutException2 = e3;
                    } else {
                        SocketTimeoutException socketTimeoutException3 = socketTimeoutException;
                        socketTimeoutException3.addSuppressed(e3);
                        socketTimeoutException2 = socketTimeoutException3;
                    }
                    int i11 = i9 + 1;
                    if (i9 >= 10) {
                        break;
                    }
                    i8++;
                    i9 = i11;
                    b8 = 0;
                }
            }
            socketTimeoutException2.getClass();
            throw socketTimeoutException2;
        } finally {
        }
    }

    /* renamed from: b */
    public static void m2142b(byte b8, byte b9, int i8, long j8) {
        if (b8 == 3) {
            throw new IOException("SNTP: Unsynchronized server");
        }
        if (b9 != 4 && b9 != 5) {
            throw new IOException(AbstractC10303E.m16467u(b9, "SNTP: Untrusted mode: "));
        }
        if (i8 == 0 || i8 > 15) {
            throw new IOException(AbstractC10303E.m16467u(i8, "SNTP: Untrusted stratum: "));
        }
        if (j8 == 0) {
            throw new IOException("SNTP: Zero transmitTime");
        }
    }

    /* renamed from: c */
    public static void m2143c() {
        synchronized (f3742b) {
        }
    }

    /* renamed from: d */
    public static long m2144d(int i8, byte[] bArr) {
        int i9 = bArr[i8];
        int i10 = bArr[i8 + 1];
        int i11 = bArr[i8 + 2];
        int i12 = bArr[i8 + 3];
        if ((i9 & 128) == 128) {
            i9 = (i9 & 127) + 128;
        }
        if ((i10 & 128) == 128) {
            i10 = (i10 & 127) + 128;
        }
        if ((i11 & 128) == 128) {
            i11 = (i11 & 127) + 128;
        }
        if ((i12 & 128) == 128) {
            i12 = (i12 & 127) + 128;
        }
        return (i9 << 24) + (i10 << 16) + (i11 << 8) + i12;
    }

    /* renamed from: e */
    public static long m2145e(int i8, byte[] bArr) {
        long m2144d = m2144d(i8, bArr);
        long m2144d2 = m2144d(i8 + 4, bArr);
        if (m2144d == 0 && m2144d2 == 0) {
            return 0L;
        }
        return ((m2144d2 * 1000) / 4294967296L) + ((m2144d - 2208988800L) * 1000);
    }
}
