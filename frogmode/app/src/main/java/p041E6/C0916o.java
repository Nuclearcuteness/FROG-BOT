package p041E6;

import java.io.Serializable;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: E6.o */
/* loaded from: classes.dex */
public final class C0916o implements InterfaceC0908g, Serializable {

    /* renamed from: m */
    public InterfaceC5040a f3275m;

    /* renamed from: n */
    public volatile Object f3276n;

    /* renamed from: o */
    public final Object f3277o;

    public C0916o(InterfaceC5040a interfaceC5040a) {
        AbstractC5444k.m9028h(interfaceC5040a, "initializer");
        this.f3275m = interfaceC5040a;
        this.f3276n = C0925x.f3290a;
        this.f3277o = this;
    }

    @Override // p041E6.InterfaceC0908g
    public final Object getValue() {
        Object obj;
        Object obj2 = this.f3276n;
        C0925x c0925x = C0925x.f3290a;
        if (obj2 != c0925x) {
            return obj2;
        }
        synchronized (this.f3277o) {
            obj = this.f3276n;
            if (obj == c0925x) {
                InterfaceC5040a interfaceC5040a = this.f3275m;
                AbstractC5444k.m9025e(interfaceC5040a);
                obj = interfaceC5040a.mo15a();
                this.f3276n = obj;
                this.f3275m = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return this.f3276n != C0925x.f3290a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
