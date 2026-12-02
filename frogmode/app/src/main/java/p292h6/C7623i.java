package p292h6;

import java.io.Serializable;

/* renamed from: h6.i */
/* loaded from: classes3.dex */
public final class C7623i implements InterfaceC7622h, Serializable {

    /* renamed from: m */
    public final transient Object f31430m = new Object();

    /* renamed from: n */
    public final InterfaceC7622h f31431n;

    /* renamed from: o */
    public volatile transient boolean f31432o;

    /* renamed from: p */
    public transient Object f31433p;

    public C7623i(InterfaceC7622h interfaceC7622h) {
        this.f31431n = interfaceC7622h;
    }

    @Override // p292h6.InterfaceC7622h
    public final Object get() {
        if (!this.f31432o) {
            synchronized (this.f31430m) {
                try {
                    if (!this.f31432o) {
                        Object obj = this.f31431n.get();
                        this.f31433p = obj;
                        this.f31432o = true;
                        return obj;
                    }
                } finally {
                }
            }
        }
        return this.f31433p;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.f31432o) {
            obj = "<supplier that returned " + this.f31433p + ">";
        } else {
            obj = this.f31431n;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
