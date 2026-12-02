package p011B2;

import p003A2.C0086o0;
import p072I2.C1740l;
import p072I2.InterfaceC1724I;
import p129P.AbstractC3489c;
import p172U1.AbstractC4668T;
import p172U1.C4711s;
import p181V1.AbstractC4881d;
import p199X1.C5642y;
import p225a2.C5872G;
import p225a2.C5889m;
import p225a2.InterfaceC5884h;
import p403u3.C11272S;

/* renamed from: B2.j */
/* loaded from: classes3.dex */
public final class C0326j extends AbstractC0317a {

    /* renamed from: A */
    public final int f1073A;

    /* renamed from: B */
    public final long f1074B;

    /* renamed from: C */
    public final C0321e f1075C;

    /* renamed from: D */
    public long f1076D;

    /* renamed from: E */
    public volatile boolean f1077E;

    /* renamed from: F */
    public boolean f1078F;

    public C0326j(InterfaceC5884h interfaceC5884h, C5889m c5889m, C4711s c4711s, int i8, Object obj, long j8, long j9, long j10, long j11, long j12, int i9, long j13, C0321e c0321e) {
        super(interfaceC5884h, c5889m, c4711s, i8, obj, j8, j9, j10, j11, j12);
        this.f1073A = i9;
        this.f1074B = j13;
        this.f1075C = c0321e;
    }

    @Override // p011B2.AbstractC0328l
    /* renamed from: a */
    public final long mo837a() {
        return this.f1083v + this.f1073A;
    }

    @Override // p011B2.AbstractC0328l
    /* renamed from: b */
    public final boolean mo838b() {
        return this.f1078F;
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public final void mo175d() {
        C11272S c11272s = this.f1010y;
        AbstractC3489c.m6427G(c11272s);
        if (this.f1076D == 0) {
            long j8 = this.f1074B;
            for (C0086o0 c0086o0 : (C0086o0[]) c11272s.f47927o) {
                if (c0086o0.f300F != j8) {
                    c0086o0.f300F = j8;
                    c0086o0.f327z = true;
                }
            }
            C0321e c0321e = this.f1075C;
            long j9 = this.f1008w;
            long j10 = j9 == -9223372036854775807L ? -9223372036854775807L : j9 - this.f1074B;
            long j11 = this.f1009x;
            c0321e.m818a(c11272s, j10, j11 != -9223372036854775807L ? j11 - this.f1074B : -9223372036854775807L);
        }
        try {
            C5889m m9751c = this.f1035n.m9751c(this.f1076D);
            C5872G c5872g = this.f1042u;
            C1740l c1740l = new C1740l(c5872g, m9751c.f23184f, c5872g.mo346w(m9751c));
            while (!this.f1077E) {
                try {
                    int mo333m = this.f1075C.f1025m.mo333m(c1740l, C0321e.f1024v);
                    AbstractC3489c.m6426F(mo333m != 1);
                    if (!(mo333m == 0)) {
                        break;
                    }
                } finally {
                    this.f1076D = c1740l.f6224p - this.f1035n.f23184f;
                }
            }
            C4711s c4711s = this.f1037p;
            if (AbstractC4668T.m7739n(c4711s.f18563m)) {
                int i8 = c4711s.f18547M;
                int i9 = c4711s.f18548N;
                if ((i8 > 1 || i9 > 1) && i8 != -1 && i9 != -1) {
                    InterfaceC1724I m18514U = c11272s.m18514U(4);
                    int i10 = i8 * i9;
                    long j12 = (this.f1041t - this.f1040s) / i10;
                    for (int i11 = 1; i11 < i10; i11++) {
                        m18514U.mo296d(0, new C5642y());
                        m18514U.mo294b(i11 * j12, 0, 0, 0, null);
                    }
                }
            }
            AbstractC4881d.m8105i(this.f1042u);
            this.f1078F = !this.f1077E;
        } catch (Throwable th) {
            AbstractC4881d.m8105i(this.f1042u);
            throw th;
        }
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public final void mo176k() {
        this.f1077E = true;
    }
}
