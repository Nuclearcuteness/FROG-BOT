package p031D4;

import p195W6.AbstractC5444k;

/* renamed from: D4.Z */
/* loaded from: classes3.dex */
public final class C0611Z {

    /* renamed from: a */
    public final int f2172a;

    /* renamed from: b */
    public final String f2173b;

    public C0611Z(int i8, String str) {
        this.f2172a = i8;
        this.f2173b = str;
    }

    /* renamed from: a */
    public final boolean m1468a() {
        return AbstractC0634w.f2255a.contains(Integer.valueOf(this.f2172a));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0611Z)) {
            return false;
        }
        C0611Z c0611z = (C0611Z) obj;
        return this.f2172a == c0611z.f2172a && AbstractC5444k.m9023c(this.f2173b, c0611z.f2173b);
    }

    public final int hashCode() {
        return this.f2173b.hashCode() + (this.f2172a * 31);
    }

    public final String toString() {
        return "GatewayClosed(code=" + this.f2172a + ", reason=" + this.f2173b + ")";
    }
}
