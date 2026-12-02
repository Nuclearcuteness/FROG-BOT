package p395t2;

import p199X1.AbstractC5617G;
import p236b2.InterfaceC6326l;

/* renamed from: t2.z */
/* loaded from: classes3.dex */
public final class C11003z implements InterfaceC6326l {

    /* renamed from: m */
    public final C10988k f46762m;

    /* renamed from: n */
    public final long f46763n;

    /* renamed from: o */
    public final int f46764o;

    /* renamed from: p */
    public long f46765p;

    /* renamed from: q */
    public int f46766q;

    public C11003z(C10988k c10988k, long j8, int i8, long j9, int i9) {
        this.f46762m = c10988k;
        this.f46763n = j8;
        this.f46764o = i8;
        this.f46765p = j9;
        this.f46766q = i9;
    }

    /* renamed from: a */
    public final float m17981a() {
        long j8 = this.f46763n;
        if (j8 != -1 && j8 != 0) {
            return AbstractC5617G.m9281Z(this.f46765p, j8);
        }
        int i8 = this.f46764o;
        if (i8 != 0) {
            return AbstractC5617G.m9281Z(this.f46766q, i8);
        }
        return -1.0f;
    }

    @Override // p236b2.InterfaceC6326l
    /* renamed from: b */
    public final void mo253b(long j8, long j9, long j10) {
        long j11 = this.f46765p + j10;
        this.f46765p = j11;
        this.f46762m.m17962f(this.f46763n, j11, m17981a());
    }
}
