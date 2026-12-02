package p031D4;

import p195W6.AbstractC5444k;

/* renamed from: D4.n */
/* loaded from: classes3.dex */
public final class C0625n implements InterfaceC0627p {

    /* renamed from: a */
    public final int f2226a;

    /* renamed from: b */
    public final String f2227b;

    public C0625n(int i8, String str) {
        this.f2226a = i8;
        this.f2227b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0625n)) {
            return false;
        }
        C0625n c0625n = (C0625n) obj;
        return this.f2226a == c0625n.f2226a && AbstractC5444k.m9023c(this.f2227b, c0625n.f2227b);
    }

    public final int hashCode() {
        return this.f2227b.hashCode() + (this.f2226a * 31);
    }

    public final String toString() {
        return "Closed(code=" + this.f2226a + ", reason=" + this.f2227b + ")";
    }
}
