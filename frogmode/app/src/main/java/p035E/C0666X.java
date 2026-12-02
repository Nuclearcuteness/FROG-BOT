package p035E;

import p129P.AbstractC3487a;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.InterfaceC5113U0;
import p241b7.C6434f;

/* renamed from: E.X */
/* loaded from: classes.dex */
public final class C0666X implements InterfaceC5113U0 {

    /* renamed from: m */
    public final int f2354m;

    /* renamed from: n */
    public final int f2355n;

    /* renamed from: o */
    public final C5136g0 f2356o;

    /* renamed from: p */
    public int f2357p;

    public C0666X(int i8, int i9, int i10) {
        this.f2354m = i9;
        this.f2355n = i10;
        int i11 = (i8 / i9) * i9;
        this.f2356o = AbstractC5157r.m8564S(AbstractC3487a.m6345m0(Math.max(i11 - i10, 0), i11 + i9 + i10), C5112U.f20651r);
        this.f2357p = i8;
    }

    /* renamed from: a */
    public final void m1536a(int i8) {
        if (i8 != this.f2357p) {
            this.f2357p = i8;
            int i9 = this.f2354m;
            int i10 = (i8 / i9) * i9;
            int i11 = this.f2355n;
            this.f2356o.setValue(AbstractC3487a.m6345m0(Math.max(i10 - i11, 0), i10 + i9 + i11));
        }
    }

    @Override // p188W.InterfaceC5113U0
    public final Object getValue() {
        return (C6434f) this.f2356o.getValue();
    }
}
