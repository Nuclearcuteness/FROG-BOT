package p055G2;

import android.content.Context;
import p172U1.C4673Y;
import p199X1.C5612B;
import p279g2.C7400B0;
import p279g2.C7410L;
import p279g2.C7452o;
import p279g2.InterfaceC7416S;
import p279g2.InterfaceC7461s0;

/* renamed from: G2.t */
/* loaded from: classes3.dex */
public final class C1235t implements InterfaceC7416S {

    /* renamed from: m */
    public boolean f4279m;

    /* renamed from: n */
    public boolean f4280n;

    /* renamed from: o */
    public final Object f4281o;

    /* renamed from: p */
    public final Object f4282p;

    /* renamed from: q */
    public Object f4283q;

    /* renamed from: r */
    public Object f4284r;

    public C1235t(C7410L c7410l, C5612B c5612b) {
        this.f4282p = c7410l;
        this.f4281o = new C7400B0(c5612b);
        this.f4279m = true;
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: P */
    public long mo1742P() {
        if (this.f4279m) {
            return ((C7400B0) this.f4281o).mo1742P();
        }
        InterfaceC7416S interfaceC7416S = (InterfaceC7416S) this.f4284r;
        interfaceC7416S.getClass();
        return interfaceC7416S.mo1742P();
    }

    /* renamed from: a */
    public void m2625a(InterfaceC7461s0 interfaceC7461s0) {
        InterfaceC7416S interfaceC7416S;
        InterfaceC7416S mo5911B = interfaceC7461s0.mo5911B();
        if (mo5911B == null || mo5911B == (interfaceC7416S = (InterfaceC7416S) this.f4284r)) {
            return;
        }
        if (interfaceC7416S != null) {
            throw new C7452o(2, new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f4284r = mo5911B;
        this.f4283q = interfaceC7461s0;
        mo5911B.mo1756g((C4673Y) ((C7400B0) this.f4281o).f30326q);
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: g */
    public void mo1756g(C4673Y c4673y) {
        InterfaceC7416S interfaceC7416S = (InterfaceC7416S) this.f4284r;
        if (interfaceC7416S != null) {
            interfaceC7416S.mo1756g(c4673y);
            c4673y = ((InterfaceC7416S) this.f4284r).mo1758k();
        }
        ((C7400B0) this.f4281o).mo1756g(c4673y);
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: k */
    public C4673Y mo1758k() {
        InterfaceC7416S interfaceC7416S = (InterfaceC7416S) this.f4284r;
        return interfaceC7416S != null ? interfaceC7416S.mo1758k() : (C4673Y) ((C7400B0) this.f4281o).f30326q;
    }

    @Override // p279g2.InterfaceC7416S
    /* renamed from: p */
    public boolean mo1761p() {
        if (this.f4279m) {
            ((C7400B0) this.f4281o).getClass();
            return false;
        }
        InterfaceC7416S interfaceC7416S = (InterfaceC7416S) this.f4284r;
        interfaceC7416S.getClass();
        return interfaceC7416S.mo1761p();
    }

    public C1235t(Context context, C1200G c1200g) {
        this.f4281o = context.getApplicationContext();
        this.f4282p = c1200g;
        this.f4284r = C5612B.f22435a;
    }
}
