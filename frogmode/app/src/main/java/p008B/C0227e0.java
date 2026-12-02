package p008B;

import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;

/* renamed from: B.e0 */
/* loaded from: classes.dex */
public final class C0227e0 implements InterfaceC0251q0 {

    /* renamed from: a */
    public final InterfaceC0192F0 f785a;

    /* renamed from: b */
    public final InterfaceC6447b f786b;

    public C0227e0(InterfaceC0192F0 interfaceC0192F0, InterfaceC6447b interfaceC6447b) {
        this.f785a = interfaceC0192F0;
        this.f786b = interfaceC6447b;
    }

    @Override // p008B.InterfaceC0251q0
    /* renamed from: a */
    public final float mo564a() {
        InterfaceC0192F0 interfaceC0192F0 = this.f785a;
        InterfaceC6447b interfaceC6447b = this.f786b;
        return interfaceC6447b.mo622i0(interfaceC0192F0.mo479b(interfaceC6447b));
    }

    @Override // p008B.InterfaceC0251q0
    /* renamed from: b */
    public final float mo565b(EnumC6458m enumC6458m) {
        InterfaceC0192F0 interfaceC0192F0 = this.f785a;
        InterfaceC6447b interfaceC6447b = this.f786b;
        return interfaceC6447b.mo622i0(interfaceC0192F0.mo481d(interfaceC6447b, enumC6458m));
    }

    @Override // p008B.InterfaceC0251q0
    /* renamed from: c */
    public final float mo566c() {
        InterfaceC0192F0 interfaceC0192F0 = this.f785a;
        InterfaceC6447b interfaceC6447b = this.f786b;
        return interfaceC6447b.mo622i0(interfaceC0192F0.mo478a(interfaceC6447b));
    }

    @Override // p008B.InterfaceC0251q0
    /* renamed from: d */
    public final float mo567d(EnumC6458m enumC6458m) {
        InterfaceC0192F0 interfaceC0192F0 = this.f785a;
        InterfaceC6447b interfaceC6447b = this.f786b;
        return interfaceC6447b.mo622i0(interfaceC0192F0.mo480c(interfaceC6447b, enumC6458m));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0227e0)) {
            return false;
        }
        C0227e0 c0227e0 = (C0227e0) obj;
        return AbstractC5444k.m9023c(this.f785a, c0227e0.f785a) && AbstractC5444k.m9023c(this.f786b, c0227e0.f786b);
    }

    public final int hashCode() {
        return this.f786b.hashCode() + (this.f785a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.f785a + ", density=" + this.f786b + ')';
    }
}
