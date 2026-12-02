package p078J;

import p005A4.AbstractC0165m;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p044F0.InterfaceC1044u;
import p050F6.C1119A;
import p062H0.AbstractC1364U;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p189W0.C5184J;
import p195W6.AbstractC5444k;
import p244c1.C6446a;
import p295i0.InterfaceC7738q;

/* renamed from: J.Z0 */
/* loaded from: classes3.dex */
public final class C1844Z0 implements InterfaceC1044u {

    /* renamed from: m */
    public final C1821N0 f6596m;

    /* renamed from: n */
    public final int f6597n;

    /* renamed from: o */
    public final C5184J f6598o;

    /* renamed from: p */
    public final InterfaceC5040a f6599p;

    public C1844Z0(C1821N0 c1821n0, int i8, C5184J c5184j, InterfaceC5040a interfaceC5040a) {
        this.f6596m = c1821n0;
        this.f6597n = i8;
        this.f6598o = c5184j;
        this.f6599p = interfaceC5040a;
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: a */
    public final /* synthetic */ int mo559a(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m398j(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p295i0.InterfaceC7738q
    /* renamed from: b */
    public final Object mo482b(Object obj, InterfaceC5044e interfaceC5044e) {
        return interfaceC5044e.mo3i(obj, this);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: e */
    public final /* synthetic */ int mo560e(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m389a(this, abstractC1364U, interfaceC0996I, i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1844Z0)) {
            return false;
        }
        C1844Z0 c1844z0 = (C1844Z0) obj;
        return AbstractC5444k.m9023c(this.f6596m, c1844z0.f6596m) && this.f6597n == c1844z0.f6597n && AbstractC5444k.m9023c(this.f6598o, c1844z0.f6598o) && AbstractC5444k.m9023c(this.f6599p, c1844z0.f6599p);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: f */
    public final /* synthetic */ int mo561f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m395g(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: g */
    public final InterfaceC0998K mo562g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(C6446a.m11054a(j8, 0, 0, 0, Integer.MAX_VALUE, 7));
        int min = Math.min(mo2100d.f3639n, C6446a.m11060g(j8));
        return interfaceC0999L.mo1534l0(mo2100d.f3638m, min, C1119A.f3913m, new C1841Y(interfaceC0999L, this, mo2100d, min, 1));
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: h */
    public final /* synthetic */ int mo563h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m392d(this, abstractC1364U, interfaceC0996I, i8);
    }

    public final int hashCode() {
        return this.f6599p.hashCode() + ((this.f6598o.hashCode() + (((this.f6596m.hashCode() * 31) + this.f6597n) * 31)) * 31);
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

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f6596m + ", cursorOffset=" + this.f6597n + ", transformedText=" + this.f6598o + ", textLayoutResultProvider=" + this.f6599p + ')';
    }
}
