package p011B2;

import p003A2.C0086o0;
import p072I2.C1740l;
import p072I2.InterfaceC1724I;
import p129P.AbstractC3489c;
import p172U1.C4711s;
import p181V1.AbstractC4881d;
import p225a2.C5872G;
import p225a2.C5889m;
import p225a2.InterfaceC5884h;
import p403u3.C11272S;

/* renamed from: B2.n */
/* loaded from: classes3.dex */
public final class C0330n extends AbstractC0317a {

    /* renamed from: A */
    public final int f1085A;

    /* renamed from: B */
    public final C4711s f1086B;

    /* renamed from: C */
    public long f1087C;

    /* renamed from: D */
    public boolean f1088D;

    public C0330n(InterfaceC5884h interfaceC5884h, C5889m c5889m, C4711s c4711s, int i8, Object obj, long j8, long j9, long j10, int i9, C4711s c4711s2) {
        super(interfaceC5884h, c5889m, c4711s, i8, obj, j8, j9, -9223372036854775807L, -9223372036854775807L, j10);
        this.f1085A = i9;
        this.f1086B = c4711s2;
    }

    @Override // p011B2.AbstractC0328l
    /* renamed from: b */
    public final boolean mo838b() {
        return this.f1088D;
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public final void mo175d() {
        C5872G c5872g = this.f1042u;
        C11272S c11272s = this.f1010y;
        AbstractC3489c.m6427G(c11272s);
        for (C0086o0 c0086o0 : (C0086o0[]) c11272s.f47927o) {
            if (c0086o0.f300F != 0) {
                c0086o0.f300F = 0L;
                c0086o0.f327z = true;
            }
        }
        InterfaceC1724I m18514U = c11272s.m18514U(this.f1085A);
        m18514U.mo298f(this.f1086B);
        try {
            long mo346w = c5872g.mo346w(this.f1035n.m9751c(this.f1087C));
            if (mo346w != -1) {
                mo346w += this.f1087C;
            }
            C1740l c1740l = new C1740l(this.f1042u, this.f1087C, mo346w);
            for (int i8 = 0; i8 != -1; i8 = m18514U.mo293a(c1740l, Integer.MAX_VALUE, true)) {
                this.f1087C += i8;
            }
            m18514U.mo294b(this.f1040s, 1, (int) this.f1087C, 0, null);
            AbstractC4881d.m8105i(c5872g);
            this.f1088D = true;
        } catch (Throwable th) {
            AbstractC4881d.m8105i(c5872g);
            throw th;
        }
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public final void mo176k() {
    }
}
