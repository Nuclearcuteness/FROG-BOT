package p290h4;

import p008B.InterfaceC0262w;
import p044F0.InterfaceC1031j;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;

/* renamed from: h4.z */
/* loaded from: classes3.dex */
public final class C7595z implements InterfaceC0262w {

    /* renamed from: a */
    public final InterfaceC0262w f31350a;

    /* renamed from: b */
    public final C7583n f31351b;

    /* renamed from: c */
    public final InterfaceC7725d f31352c;

    /* renamed from: d */
    public final InterfaceC1031j f31353d;

    public C7595z(InterfaceC0262w interfaceC0262w, C7583n c7583n, InterfaceC7725d interfaceC7725d, InterfaceC1031j interfaceC1031j) {
        this.f31350a = interfaceC0262w;
        this.f31351b = c7583n;
        this.f31352c = interfaceC7725d;
        this.f31353d = interfaceC1031j;
    }

    @Override // p008B.InterfaceC0262w
    /* renamed from: a */
    public final InterfaceC7738q mo590a(InterfaceC7738q interfaceC7738q, InterfaceC7725d interfaceC7725d) {
        return this.f31350a.mo590a(interfaceC7738q, interfaceC7725d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7595z)) {
            return false;
        }
        C7595z c7595z = (C7595z) obj;
        return AbstractC5444k.m9023c(this.f31350a, c7595z.f31350a) && this.f31351b.equals(c7595z.f31351b) && AbstractC5444k.m9023c(this.f31352c, c7595z.f31352c) && AbstractC5444k.m9023c(this.f31353d, c7595z.f31353d) && Float.compare(1.0f, 1.0f) == 0;
    }

    public final int hashCode() {
        return ((Float.floatToIntBits(1.0f) + ((this.f31353d.hashCode() + ((this.f31352c.hashCode() + ((this.f31351b.hashCode() + (this.f31350a.hashCode() * 31)) * 961)) * 31)) * 31)) * 961) + 1231;
    }

    public final String toString() {
        return "RealSubcomposeAsyncImageScope(parentScope=" + this.f31350a + ", painter=" + this.f31351b + ", contentDescription=null, alignment=" + this.f31352c + ", contentScale=" + this.f31353d + ", alpha=1.0, colorFilter=null, clipToBounds=true)";
    }
}
