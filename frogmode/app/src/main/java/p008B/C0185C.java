package p008B;

import p053G0.InterfaceC1178c;
import p053G0.InterfaceC1182g;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7738q;

/* renamed from: B.C */
/* loaded from: classes.dex */
public final class C0185C implements InterfaceC1178c {

    /* renamed from: m */
    public final InterfaceC5042c f651m;

    /* renamed from: n */
    public InterfaceC0192F0 f652n;

    public C0185C(InterfaceC5042c interfaceC5042c) {
        this.f651m = interfaceC5042c;
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0185C) && ((C0185C) obj).f651m == this.f651m;
    }

    public final int hashCode() {
        return this.f651m.hashCode();
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7738q mo483j(InterfaceC7738q interfaceC7738q) {
        return AbstractC5147m.m8434e(this, interfaceC7738q);
    }

    @Override // p053G0.InterfaceC1178c
    /* renamed from: k */
    public final void mo484k(InterfaceC1182g interfaceC1182g) {
        InterfaceC0192F0 interfaceC0192F0 = (InterfaceC0192F0) interfaceC1182g.mo880m(AbstractC0200J0.f696a);
        if (AbstractC5444k.m9023c(interfaceC0192F0, this.f652n)) {
            return;
        }
        this.f652n = interfaceC0192F0;
        this.f651m.mo350c(interfaceC0192F0);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: l */
    public final boolean mo485l(InterfaceC5042c interfaceC5042c) {
        return ((Boolean) interfaceC5042c.mo350c(this)).booleanValue();
    }
}
