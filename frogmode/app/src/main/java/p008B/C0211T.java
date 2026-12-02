package p008B;

import p041E6.C0907f;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p188W.AbstractC5147m;
import p244c1.C6446a;
import p384s.C10828h;
import p407v.AbstractC11375i;

/* renamed from: B.T */
/* loaded from: classes3.dex */
public final class C0211T {

    /* renamed from: a */
    public InterfaceC0996I f728a;

    /* renamed from: b */
    public AbstractC1007U f729b;

    /* renamed from: c */
    public InterfaceC0996I f730c;

    /* renamed from: d */
    public AbstractC1007U f731d;

    /* renamed from: e */
    public C10828h f732e;

    /* renamed from: f */
    public C10828h f733f;

    /* renamed from: a */
    public final C10828h m532a(int i8, int i9, boolean z8) {
        int m18602c = AbstractC11375i.m18602c(2);
        if (m18602c == 0 || m18602c == 1) {
            return null;
        }
        if (m18602c == 2) {
            if (z8) {
                return this.f732e;
            }
            return null;
        }
        if (m18602c != 3) {
            throw new C0907f();
        }
        if (z8) {
            return this.f732e;
        }
        if (i8 + 1 < 0 || i9 < 0) {
            return null;
        }
        return this.f733f;
    }

    /* renamed from: b */
    public final void m533b(InterfaceC0996I interfaceC0996I, InterfaceC0996I interfaceC0996I2, long j8) {
        long m547i = AbstractC0220b.m547i(1, j8);
        if (interfaceC0996I != null) {
            int m11060g = C6446a.m11060g(m547i);
            C0189E c0189e = AbstractC0209Q.f724a;
            int mo2097O = interfaceC0996I.mo2097O(m11060g);
            this.f732e = new C10828h(C10828h.m17389a(mo2097O, interfaceC0996I.mo2099W(mo2097O)));
            this.f728a = interfaceC0996I instanceof InterfaceC0996I ? interfaceC0996I : null;
            this.f729b = null;
        }
        if (interfaceC0996I2 != null) {
            int m11060g2 = C6446a.m11060g(m547i);
            C0189E c0189e2 = AbstractC0209Q.f724a;
            int mo2097O2 = interfaceC0996I2.mo2097O(m11060g2);
            this.f733f = new C10828h(C10828h.m17389a(mo2097O2, interfaceC0996I2.mo2099W(mo2097O2)));
            this.f730c = interfaceC0996I2 instanceof InterfaceC0996I ? interfaceC0996I2 : null;
            this.f731d = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0211T)) {
            return false;
        }
        ((C0211T) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return AbstractC11375i.m18602c(2) * 961;
    }

    public final String toString() {
        return AbstractC5147m.m8443n("FlowLayoutOverflowState(type=", "Clip", ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)");
    }
}
