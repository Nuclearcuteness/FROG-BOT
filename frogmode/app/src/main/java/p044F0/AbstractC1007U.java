package p044F0;

import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p244c1.C6446a;
import p244c1.C6457l;
import p385s0.C10849c;

/* renamed from: F0.U */
/* loaded from: classes.dex */
public abstract class AbstractC1007U {

    /* renamed from: m */
    public int f3638m;

    /* renamed from: n */
    public int f3639n;

    /* renamed from: o */
    public long f3640o = AbstractC3487a.m6332g(0, 0);

    /* renamed from: p */
    public long f3641p = AbstractC1009W.f3644a;

    /* renamed from: q */
    public long f3642q = 0;

    /* renamed from: Y */
    public abstract int mo2115Y(C1037n c1037n);

    /* renamed from: Z */
    public int mo2116Z() {
        return (int) (this.f3640o & 4294967295L);
    }

    /* renamed from: a0 */
    public int mo2117a0() {
        return (int) (this.f3640o >> 32);
    }

    /* renamed from: d0 */
    public final void m2118d0() {
        this.f3638m = AbstractC3487a.m6301E((int) (this.f3640o >> 32), C6446a.m11063j(this.f3641p), C6446a.m11061h(this.f3641p));
        int m6301E = AbstractC3487a.m6301E((int) (this.f3640o & 4294967295L), C6446a.m11062i(this.f3641p), C6446a.m11060g(this.f3641p));
        this.f3639n = m6301E;
        int i8 = this.f3638m;
        long j8 = this.f3640o;
        this.f3642q = AbstractC3489c.m6465j((i8 - ((int) (j8 >> 32))) / 2, (m6301E - ((int) (4294967295L & j8))) / 2);
    }

    /* renamed from: e0 */
    public abstract void mo2119e0(long j8, float f8, InterfaceC5042c interfaceC5042c);

    /* renamed from: g0 */
    public void mo2120g0(long j8, float f8, C10849c c10849c) {
        mo2119e0(j8, f8, null);
    }

    /* renamed from: h */
    public /* synthetic */ Object mo2102h() {
        return null;
    }

    /* renamed from: h0 */
    public final void m2121h0(long j8) {
        if (C6457l.m11147a(this.f3640o, j8)) {
            return;
        }
        this.f3640o = j8;
        m2118d0();
    }

    /* renamed from: m0 */
    public final void m2122m0(long j8) {
        if (C6446a.m11055b(this.f3641p, j8)) {
            return;
        }
        this.f3641p = j8;
        m2118d0();
    }
}
