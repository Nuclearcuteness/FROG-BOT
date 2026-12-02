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

/* renamed from: J.Z */
/* loaded from: classes3.dex */
public final class C1843Z implements InterfaceC1044u {

    /* renamed from: m */
    public final C1821N0 f6592m;

    /* renamed from: n */
    public final int f6593n;

    /* renamed from: o */
    public final C5184J f6594o;

    /* renamed from: p */
    public final InterfaceC5040a f6595p;

    public C1843Z(C1821N0 c1821n0, int i8, C5184J c5184j, InterfaceC5040a interfaceC5040a) {
        this.f6592m = c1821n0;
        this.f6593n = i8;
        this.f6594o = c5184j;
        this.f6595p = interfaceC5040a;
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
        if (!(obj instanceof C1843Z)) {
            return false;
        }
        C1843Z c1843z = (C1843Z) obj;
        return AbstractC5444k.m9023c(this.f6592m, c1843z.f6592m) && this.f6593n == c1843z.f6593n && AbstractC5444k.m9023c(this.f6594o, c1843z.f6594o) && AbstractC5444k.m9023c(this.f6595p, c1843z.f6595p);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: f */
    public final /* synthetic */ int mo561f(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m395g(this, abstractC1364U, interfaceC0996I, i8);
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: g */
    public final InterfaceC0998K mo562g(InterfaceC0999L interfaceC0999L, InterfaceC0996I interfaceC0996I, long j8) {
        long j9;
        if (interfaceC0996I.mo2098U(C6446a.m11060g(j8)) < C6446a.m11061h(j8)) {
            j9 = j8;
        } else {
            j9 = j8;
            j8 = C6446a.m11054a(j9, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        AbstractC1007U mo2100d = interfaceC0996I.mo2100d(j8);
        int min = Math.min(mo2100d.f3638m, C6446a.m11061h(j9));
        return interfaceC0999L.mo1534l0(min, mo2100d.f3639n, C1119A.f3913m, new C1841Y(interfaceC0999L, this, mo2100d, min, 0));
    }

    @Override // p044F0.InterfaceC1044u
    /* renamed from: h */
    public final /* synthetic */ int mo563h(AbstractC1364U abstractC1364U, InterfaceC0996I interfaceC0996I, int i8) {
        return AbstractC0165m.m392d(this, abstractC1364U, interfaceC0996I, i8);
    }

    public final int hashCode() {
        return this.f6595p.hashCode() + ((this.f6594o.hashCode() + (((this.f6592m.hashCode() * 31) + this.f6593n) * 31)) * 31);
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
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f6592m + ", cursorOffset=" + this.f6593n + ", transformedText=" + this.f6594o + ", textLayoutResultProvider=" + this.f6595p + ')';
    }
}
