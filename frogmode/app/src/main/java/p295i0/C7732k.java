package p295i0;

import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: i0.k */
/* loaded from: classes.dex */
public final class C7732k implements InterfaceC7738q {

    /* renamed from: m */
    public final InterfaceC7738q f31620m;

    /* renamed from: n */
    public final InterfaceC7738q f31621n;

    public C7732k(InterfaceC7738q interfaceC7738q, InterfaceC7738q interfaceC7738q2) {
        this.f31620m = interfaceC7738q;
        this.f31621n = interfaceC7738q2;
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return this.f31621n.mo482b(this.f31620m.mo482b(obj, interfaceC5044e), interfaceC5044e);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7732k)) {
            return false;
        }
        C7732k c7732k = (C7732k) obj;
        return AbstractC5444k.m9023c(this.f31620m, c7732k.f31620m) && AbstractC5444k.m9023c(this.f31621n, c7732k.f31621n);
    }

    public final int hashCode() {
        return (this.f31621n.hashCode() * 31) + this.f31620m.hashCode();
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7738q mo483j(InterfaceC7738q interfaceC7738q) {
        return AbstractC5147m.m8434e(this, interfaceC7738q);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: l */
    public final boolean mo485l(InterfaceC5042c interfaceC5042c) {
        return this.f31620m.mo485l(interfaceC5042c) && this.f31621n.mo485l(interfaceC5042c);
    }

    public final String toString() {
        return AbstractC5147m.m8447r(new StringBuilder("["), (String) mo482b("", C7731j.f31619n), ']');
    }
}
