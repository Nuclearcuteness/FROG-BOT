package p121O0;

import p041E6.InterfaceC0906e;
import p195W6.AbstractC5444k;

/* renamed from: O0.a */
/* loaded from: classes.dex */
public final class C3213a {

    /* renamed from: a */
    public final String f11578a;

    /* renamed from: b */
    public final InterfaceC0906e f11579b;

    public C3213a(String str, InterfaceC0906e interfaceC0906e) {
        this.f11578a = str;
        this.f11579b = interfaceC0906e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3213a)) {
            return false;
        }
        C3213a c3213a = (C3213a) obj;
        return AbstractC5444k.m9023c(this.f11578a, c3213a.f11578a) && AbstractC5444k.m9023c(this.f11579b, c3213a.f11579b);
    }

    public final int hashCode() {
        String str = this.f11578a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        InterfaceC0906e interfaceC0906e = this.f11579b;
        return hashCode + (interfaceC0906e != null ? interfaceC0906e.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f11578a + ", action=" + this.f11579b + ')';
    }
}
