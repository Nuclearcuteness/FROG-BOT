package p308j2;

import p003A2.InterfaceC0088p0;
import p172U1.C4711s;
import p199X1.AbstractC5617G;
import p262e2.C6939f;
import p317k2.C8978g;
import p403u3.C11272S;

/* renamed from: j2.l */
/* loaded from: classes3.dex */
public final class C8923l implements InterfaceC0088p0 {

    /* renamed from: m */
    public final C4711s f37367m;

    /* renamed from: o */
    public long[] f37369o;

    /* renamed from: p */
    public boolean f37370p;

    /* renamed from: q */
    public C8978g f37371q;

    /* renamed from: r */
    public boolean f37372r;

    /* renamed from: s */
    public int f37373s;

    /* renamed from: n */
    public final C11272S f37368n = new C11272S(17);

    /* renamed from: t */
    public long f37374t = -9223372036854775807L;

    public C8923l(C8978g c8978g, C4711s c4711s, boolean z8) {
        this.f37367m = c4711s;
        this.f37371q = c8978g;
        this.f37369o = c8978g.f37596b;
        m14882a(c8978g, z8);
    }

    /* renamed from: a */
    public final void m14882a(C8978g c8978g, boolean z8) {
        int i8 = this.f37373s;
        long j8 = -9223372036854775807L;
        long j9 = i8 == 0 ? -9223372036854775807L : this.f37369o[i8 - 1];
        this.f37370p = z8;
        this.f37371q = c8978g;
        long[] jArr = c8978g.f37596b;
        this.f37369o = jArr;
        long j10 = this.f37374t;
        if (j10 == -9223372036854775807L) {
            if (j9 != -9223372036854775807L) {
                this.f37373s = AbstractC5617G.m9282a(jArr, j9, false);
            }
        } else {
            int m9282a = AbstractC5617G.m9282a(jArr, j10, true);
            this.f37373s = m9282a;
            if (this.f37370p && m9282a == this.f37369o.length) {
                j8 = j10;
            }
            this.f37374t = j8;
        }
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: e */
    public final boolean mo178e() {
        return true;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: i */
    public final int mo179i(C11272S c11272s, C6939f c6939f, int i8) {
        int i9 = this.f37373s;
        boolean z8 = i9 == this.f37369o.length;
        if (z8 && !this.f37370p) {
            c6939f.f22682n = 4;
            return -4;
        }
        if ((i8 & 2) != 0 || !this.f37372r) {
            c11272s.f47927o = this.f37367m;
            this.f37372r = true;
            return -5;
        }
        if (z8) {
            return -3;
        }
        if ((i8 & 1) == 0) {
            this.f37373s = i9 + 1;
        }
        if ((i8 & 4) == 0) {
            byte[] m18500E = this.f37368n.m18500E(this.f37371q.f37595a[i9]);
            c6939f.m12236h(m18500E.length);
            c6939f.f27786q.put(m18500E);
        }
        c6939f.f27788s = this.f37369o[i9];
        c6939f.f22682n = 1;
        return -4;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: w */
    public final int mo180w(long j8) {
        int max = Math.max(this.f37373s, AbstractC5617G.m9282a(this.f37369o, j8, true));
        int i8 = max - this.f37373s;
        this.f37373s = max;
        return i8;
    }

    @Override // p003A2.InterfaceC0088p0
    /* renamed from: c */
    public final void mo177c() {
    }
}
