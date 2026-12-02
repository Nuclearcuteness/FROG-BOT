package p008B;

import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;

/* renamed from: B.F */
/* loaded from: classes.dex */
public final class C0191F implements InterfaceC0192F0 {

    /* renamed from: a */
    public final InterfaceC0192F0 f660a;

    /* renamed from: b */
    public final InterfaceC0192F0 f661b;

    public C0191F(InterfaceC0192F0 interfaceC0192F0, InterfaceC0192F0 interfaceC0192F02) {
        this.f660a = interfaceC0192F0;
        this.f661b = interfaceC0192F02;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: a */
    public final int mo478a(InterfaceC6447b interfaceC6447b) {
        int mo478a = this.f660a.mo478a(interfaceC6447b) - this.f661b.mo478a(interfaceC6447b);
        if (mo478a < 0) {
            return 0;
        }
        return mo478a;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: b */
    public final int mo479b(InterfaceC6447b interfaceC6447b) {
        int mo479b = this.f660a.mo479b(interfaceC6447b) - this.f661b.mo479b(interfaceC6447b);
        if (mo479b < 0) {
            return 0;
        }
        return mo479b;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: c */
    public final int mo480c(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        int mo480c = this.f660a.mo480c(interfaceC6447b, enumC6458m) - this.f661b.mo480c(interfaceC6447b, enumC6458m);
        if (mo480c < 0) {
            return 0;
        }
        return mo480c;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: d */
    public final int mo481d(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        int mo481d = this.f660a.mo481d(interfaceC6447b, enumC6458m) - this.f661b.mo481d(interfaceC6447b, enumC6458m);
        if (mo481d < 0) {
            return 0;
        }
        return mo481d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0191F)) {
            return false;
        }
        C0191F c0191f = (C0191F) obj;
        return AbstractC5444k.m9023c(c0191f.f660a, this.f660a) && AbstractC5444k.m9023c(c0191f.f661b, this.f661b);
    }

    public final int hashCode() {
        return this.f661b.hashCode() + (this.f660a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.f660a + " - " + this.f661b + ')';
    }
}
