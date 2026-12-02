package p041E6;

import java.io.Serializable;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: E6.C */
/* loaded from: classes.dex */
public final class C0901C implements InterfaceC0908g, Serializable {

    /* renamed from: m */
    public InterfaceC5040a f3256m;

    /* renamed from: n */
    public Object f3257n;

    @Override // p041E6.InterfaceC0908g
    public final Object getValue() {
        if (this.f3257n == C0925x.f3290a) {
            InterfaceC5040a interfaceC5040a = this.f3256m;
            AbstractC5444k.m9025e(interfaceC5040a);
            this.f3257n = interfaceC5040a.mo15a();
            this.f3256m = null;
        }
        return this.f3257n;
    }

    public final String toString() {
        return this.f3257n != C0925x.f3290a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
