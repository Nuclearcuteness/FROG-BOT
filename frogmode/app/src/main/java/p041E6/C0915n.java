package p041E6;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p005A4.AbstractC0165m;
import p186V6.InterfaceC5040a;

/* renamed from: E6.n */
/* loaded from: classes.dex */
public final class C0915n implements InterfaceC0908g, Serializable {

    /* renamed from: o */
    public static final AtomicReferenceFieldUpdater f3272o = AtomicReferenceFieldUpdater.newUpdater(C0915n.class, Object.class, "n");

    /* renamed from: m */
    public volatile InterfaceC5040a f3273m;

    /* renamed from: n */
    public volatile Object f3274n;

    @Override // p041E6.InterfaceC0908g
    public final Object getValue() {
        Object obj = this.f3274n;
        if (obj != C0925x.f3290a) {
            return obj;
        }
        InterfaceC5040a interfaceC5040a = this.f3273m;
        if (interfaceC5040a != null) {
            Object mo15a = interfaceC5040a.mo15a();
            if (AbstractC0165m.m386I(f3272o, this, mo15a)) {
                this.f3273m = null;
                return mo15a;
            }
        }
        return this.f3274n;
    }

    public final String toString() {
        return this.f3274n != C0925x.f3290a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
