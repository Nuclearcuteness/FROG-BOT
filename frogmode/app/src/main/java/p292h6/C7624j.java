package p292h6;

import p055G2.C1240y;

/* renamed from: h6.j */
/* loaded from: classes3.dex */
public final class C7624j implements InterfaceC7622h {

    /* renamed from: p */
    public static final C1240y f31434p = new C1240y(4);

    /* renamed from: m */
    public final Object f31435m = new Object();

    /* renamed from: n */
    public volatile InterfaceC7622h f31436n;

    /* renamed from: o */
    public Object f31437o;

    public C7624j(InterfaceC7622h interfaceC7622h) {
        this.f31436n = interfaceC7622h;
    }

    @Override // p292h6.InterfaceC7622h
    public final Object get() {
        InterfaceC7622h interfaceC7622h = this.f31436n;
        C1240y c1240y = f31434p;
        if (interfaceC7622h != c1240y) {
            synchronized (this.f31435m) {
                try {
                    if (this.f31436n != c1240y) {
                        Object obj = this.f31436n.get();
                        this.f31437o = obj;
                        this.f31436n = c1240y;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f31437o;
    }

    public final String toString() {
        Object obj = this.f31436n;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == f31434p) {
            obj = "<supplier that returned " + this.f31437o + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
