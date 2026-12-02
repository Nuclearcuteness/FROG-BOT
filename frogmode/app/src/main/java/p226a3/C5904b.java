package p226a3;

import java.util.ArrayDeque;
import p072I2.C1740l;
import p189W0.C5179E;

/* renamed from: a3.b */
/* loaded from: classes3.dex */
public final class C5904b {

    /* renamed from: a */
    public final byte[] f23228a = new byte[8];

    /* renamed from: b */
    public final ArrayDeque f23229b = new ArrayDeque();

    /* renamed from: c */
    public final C5907e f23230c = new C5907e();

    /* renamed from: d */
    public C5179E f23231d;

    /* renamed from: e */
    public int f23232e;

    /* renamed from: f */
    public int f23233f;

    /* renamed from: g */
    public long f23234g;

    /* renamed from: a */
    public final long m9769a(C1740l c1740l, int i8) {
        c1740l.mo1759m(this.f23228a, 0, i8, false);
        long j8 = 0;
        for (int i9 = 0; i9 < i8; i9++) {
            j8 = (j8 << 8) | (r0[i9] & 255);
        }
        return j8;
    }
}
