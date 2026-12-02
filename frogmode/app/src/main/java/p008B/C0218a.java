package p008B;

import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5136g0;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p334m1.C10110b;
import p394t1.C10955m0;

/* renamed from: B.a */
/* loaded from: classes.dex */
public final class C0218a implements InterfaceC0192F0 {

    /* renamed from: a */
    public final int f762a;

    /* renamed from: b */
    public final String f763b;

    /* renamed from: c */
    public final C5136g0 f764c;

    /* renamed from: d */
    public final C5136g0 f765d;

    public C0218a(int i8, String str) {
        this.f762a = i8;
        this.f763b = str;
        C10110b c10110b = C10110b.f43289e;
        C5112U c5112u = C5112U.f20651r;
        this.f764c = AbstractC5157r.m8564S(c10110b, c5112u);
        this.f765d = AbstractC5157r.m8564S(Boolean.TRUE, c5112u);
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: a */
    public final int mo478a(InterfaceC6447b interfaceC6447b) {
        return m537e().f43291b;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: b */
    public final int mo479b(InterfaceC6447b interfaceC6447b) {
        return m537e().f43293d;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: c */
    public final int mo480c(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        return m537e().f43290a;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: d */
    public final int mo481d(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        return m537e().f43292c;
    }

    /* renamed from: e */
    public final C10110b m537e() {
        return (C10110b) this.f764c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0218a) {
            return this.f762a == ((C0218a) obj).f762a;
        }
        return false;
    }

    /* renamed from: f */
    public final void m538f(C10955m0 c10955m0, int i8) {
        int i9 = this.f762a;
        if (i8 == 0 || (i8 & i9) != 0) {
            this.f764c.setValue(c10955m0.f46590a.mo17840f(i9));
            this.f765d.setValue(Boolean.valueOf(c10955m0.f46590a.mo17845p(i9)));
        }
    }

    public final int hashCode() {
        return this.f762a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f763b);
        sb.append('(');
        sb.append(m537e().f43290a);
        sb.append(", ");
        sb.append(m537e().f43291b);
        sb.append(", ");
        sb.append(m537e().f43292c);
        sb.append(", ");
        return AbstractC5147m.m8446q(sb, m537e().f43293d, ')');
    }
}
