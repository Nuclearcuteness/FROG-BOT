package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.J1 */
/* loaded from: classes3.dex */
public final class C2121J1 {

    /* renamed from: a */
    public final int f7683a;

    /* renamed from: b */
    public final String f7684b;

    public C2121J1(int i8, String str) {
        AbstractC5444k.m9028h(str, "gateKey");
        this.f7683a = i8;
        this.f7684b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2121J1)) {
            return false;
        }
        C2121J1 c2121j1 = (C2121J1) obj;
        return this.f7683a == c2121j1.f7683a && AbstractC5444k.m9023c(this.f7684b, c2121j1.f7684b);
    }

    public final int hashCode() {
        return this.f7684b.hashCode() + (this.f7683a * 31);
    }

    public final String toString() {
        return "Episode(number=" + this.f7683a + ", gateKey=" + this.f7684b + ")";
    }
}
