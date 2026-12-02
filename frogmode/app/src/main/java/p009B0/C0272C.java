package p009B0;

import p003A2.C0047P;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7738q;

/* renamed from: B0.C */
/* loaded from: classes3.dex */
public final class C0272C implements InterfaceC0270A {

    /* renamed from: m */
    public C0273D f891m;

    /* renamed from: n */
    public C0275F f892n;

    /* renamed from: o */
    public boolean f893o;

    /* renamed from: p */
    public final C0047P f894p = new C0047P(this);

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    /* renamed from: i */
    public final InterfaceC5042c m593i() {
        C0273D c0273d = this.f891m;
        if (c0273d != null) {
            return c0273d;
        }
        AbstractC5444k.m9032l("onTouchEvent");
        throw null;
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: j */
    public final /* synthetic */ InterfaceC7738q mo483j(InterfaceC7738q interfaceC7738q) {
        return AbstractC5147m.m8434e(this, interfaceC7738q);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: l */
    public final boolean mo485l(InterfaceC5042c interfaceC5042c) {
        return ((Boolean) interfaceC5042c.mo350c(this)).booleanValue();
    }

    /* renamed from: o */
    public final C0047P m594o() {
        return this.f894p;
    }
}
