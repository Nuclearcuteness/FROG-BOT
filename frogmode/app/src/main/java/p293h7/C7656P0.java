package p293h7;

import p041E6.C0911j;
import p093K6.C2718e;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p340m7.AbstractC10203a;
import p340m7.C10222t;

/* renamed from: h7.P0 */
/* loaded from: classes.dex */
public final class C7656P0 extends C10222t {

    /* renamed from: q */
    public final ThreadLocal f31477q;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7656P0(InterfaceC2717d interfaceC2717d, InterfaceC2723j interfaceC2723j) {
        super(interfaceC2717d, interfaceC2723j.mo3363z(r0) == null ? interfaceC2723j.mo3362t(r0) : interfaceC2723j);
        C7658Q0 c7658q0 = C7658Q0.f31479m;
        this.f31477q = new ThreadLocal();
        if (interfaceC2717d.mo620h().mo3363z(C2718e.f9704m) instanceof AbstractC7719z) {
            return;
        }
        Object m16311l = AbstractC10203a.m16311l(interfaceC2723j, null);
        AbstractC10203a.m16305f(interfaceC2723j, m16311l);
        m13270r0(interfaceC2723j, m16311l);
    }

    /* renamed from: q0 */
    public final boolean m13269q0() {
        boolean z8 = this.threadLocalIsSet && this.f31477q.get() == null;
        this.f31477q.remove();
        return !z8;
    }

    /* renamed from: r0 */
    public final void m13270r0(InterfaceC2723j interfaceC2723j, Object obj) {
        this.threadLocalIsSet = true;
        this.f31477q.set(new C0911j(interfaceC2723j, obj));
    }

    @Override // p340m7.C10222t, p293h7.C7716x0
    /* renamed from: y */
    public final void mo13261y(Object obj) {
        if (this.threadLocalIsSet) {
            C0911j c0911j = (C0911j) this.f31477q.get();
            if (c0911j != null) {
                AbstractC10203a.m16305f((InterfaceC2723j) c0911j.f3268m, c0911j.f3269n);
            }
            this.f31477q.remove();
        }
        Object m13245z = AbstractC7635F.m13245z(obj);
        InterfaceC2717d interfaceC2717d = this.f43609p;
        InterfaceC2723j mo620h = interfaceC2717d.mo620h();
        Object m16311l = AbstractC10203a.m16311l(mo620h, null);
        C7656P0 m13215G = m16311l != AbstractC10203a.f43575e ? AbstractC7635F.m13215G(interfaceC2717d, mo620h, m16311l) : null;
        try {
            this.f43609p.mo623k(m13245z);
            if (m13215G == null || m13215G.m13269q0()) {
                AbstractC10203a.m16305f(mo620h, m16311l);
            }
        } catch (Throwable th) {
            if (m13215G == null || m13215G.m13269q0()) {
                AbstractC10203a.m16305f(mo620h, m16311l);
            }
            throw th;
        }
    }
}
