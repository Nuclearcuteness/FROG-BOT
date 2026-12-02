package p008B;

import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;

/* renamed from: B.B0 */
/* loaded from: classes.dex */
public final class C0184B0 implements InterfaceC0192F0 {

    /* renamed from: a */
    public final InterfaceC0192F0 f649a;

    /* renamed from: b */
    public final InterfaceC0192F0 f650b;

    public C0184B0(InterfaceC0192F0 interfaceC0192F0, InterfaceC0192F0 interfaceC0192F02) {
        this.f649a = interfaceC0192F0;
        this.f650b = interfaceC0192F02;
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: a */
    public final int mo478a(InterfaceC6447b interfaceC6447b) {
        return Math.max(this.f649a.mo478a(interfaceC6447b), this.f650b.mo478a(interfaceC6447b));
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: b */
    public final int mo479b(InterfaceC6447b interfaceC6447b) {
        return Math.max(this.f649a.mo479b(interfaceC6447b), this.f650b.mo479b(interfaceC6447b));
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: c */
    public final int mo480c(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        return Math.max(this.f649a.mo480c(interfaceC6447b, enumC6458m), this.f650b.mo480c(interfaceC6447b, enumC6458m));
    }

    @Override // p008B.InterfaceC0192F0
    /* renamed from: d */
    public final int mo481d(InterfaceC6447b interfaceC6447b, EnumC6458m enumC6458m) {
        return Math.max(this.f649a.mo481d(interfaceC6447b, enumC6458m), this.f650b.mo481d(interfaceC6447b, enumC6458m));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0184B0)) {
            return false;
        }
        C0184B0 c0184b0 = (C0184B0) obj;
        return AbstractC5444k.m9023c(c0184b0.f649a, this.f649a) && AbstractC5444k.m9023c(c0184b0.f650b, this.f650b);
    }

    public final int hashCode() {
        return (this.f650b.hashCode() * 31) + this.f649a.hashCode();
    }

    public final String toString() {
        return "(" + this.f649a + " ∪ " + this.f650b + ')';
    }
}
