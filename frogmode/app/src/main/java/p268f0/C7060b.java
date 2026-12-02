package p268f0;

import p001A0.C0020b;
import p129P.AbstractC3489c;
import p188W.C5112U;
import p188W.InterfaceC5170x0;
import p247c4.C6491A;
import p277g0.InterfaceC7363p;

/* renamed from: f0.b */
/* loaded from: classes.dex */
public final class C7060b implements InterfaceC5170x0 {

    /* renamed from: m */
    public InterfaceC7072n f28403m;

    /* renamed from: n */
    public InterfaceC7069k f28404n;

    /* renamed from: o */
    public String f28405o;

    /* renamed from: p */
    public Object f28406p;

    /* renamed from: q */
    public Object[] f28407q;

    /* renamed from: r */
    public InterfaceC7068j f28408r;

    /* renamed from: s */
    public final C0020b f28409s = new C0020b(28, this);

    public C7060b(InterfaceC7072n interfaceC7072n, InterfaceC7069k interfaceC7069k, String str, Object obj, Object[] objArr) {
        this.f28403m = interfaceC7072n;
        this.f28404n = interfaceC7069k;
        this.f28405o = str;
        this.f28406p = obj;
        this.f28407q = objArr;
    }

    /* renamed from: a */
    public final void m12398a() {
        String m6439S;
        InterfaceC7069k interfaceC7069k = this.f28404n;
        if (this.f28408r != null) {
            throw new IllegalArgumentException(("entry(" + this.f28408r + ") is not null").toString());
        }
        if (interfaceC7069k != null) {
            C0020b c0020b = this.f28409s;
            Object mo15a = c0020b.mo15a();
            if (mo15a == null || interfaceC7069k.mo1553a(mo15a)) {
                this.f28408r = interfaceC7069k.mo1555c(this.f28405o, c0020b);
                return;
            }
            if (mo15a instanceof InterfaceC7363p) {
                InterfaceC7363p interfaceC7363p = (InterfaceC7363p) mo15a;
                if (interfaceC7363p.mo8385c() == C5112U.f20648o || interfaceC7363p.mo8385c() == C5112U.f20651r || interfaceC7363p.mo8385c() == C5112U.f20649p) {
                    m6439S = "MutableState containing " + interfaceC7363p.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    m6439S = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                m6439S = AbstractC3489c.m6439S(mo15a);
            }
            throw new IllegalArgumentException(m6439S);
        }
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: b */
    public final void mo1540b() {
        m12398a();
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: c */
    public final void mo1541c() {
        InterfaceC7068j interfaceC7068j = this.f28408r;
        if (interfaceC7068j != null) {
            ((C6491A) interfaceC7068j).m11290a0();
        }
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: d */
    public final void mo1542d() {
        InterfaceC7068j interfaceC7068j = this.f28408r;
        if (interfaceC7068j != null) {
            ((C6491A) interfaceC7068j).m11290a0();
        }
    }
}
