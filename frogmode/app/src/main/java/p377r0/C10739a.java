package p377r0;

import p195W6.AbstractC5444k;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p271f3.AbstractC7166j;
import p350o0.C10336f;
import p359p0.InterfaceC10545u;

/* renamed from: r0.a */
/* loaded from: classes.dex */
public final class C10739a {

    /* renamed from: a */
    public InterfaceC6447b f45696a;

    /* renamed from: b */
    public EnumC6458m f45697b;

    /* renamed from: c */
    public InterfaceC10545u f45698c;

    /* renamed from: d */
    public long f45699d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10739a)) {
            return false;
        }
        C10739a c10739a = (C10739a) obj;
        return AbstractC5444k.m9023c(this.f45696a, c10739a.f45696a) && this.f45697b == c10739a.f45697b && AbstractC5444k.m9023c(this.f45698c, c10739a.f45698c) && C10336f.m16551a(this.f45699d, c10739a.f45699d);
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f45699d) + ((this.f45698c.hashCode() + ((this.f45697b.hashCode() + (this.f45696a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f45696a + ", layoutDirection=" + this.f45697b + ", canvas=" + this.f45698c + ", size=" + ((Object) C10336f.m16558h(this.f45699d)) + ')';
    }
}
