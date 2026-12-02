package p057G4;

import p195W6.AbstractC5444k;

/* renamed from: G4.O */
/* loaded from: classes3.dex */
public final class C1257O {

    /* renamed from: a */
    public final long f4353a;

    /* renamed from: b */
    public final String f4354b;

    public C1257O(long j8, String str) {
        AbstractC5444k.m9028h(str, "text");
        this.f4353a = j8;
        this.f4354b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1257O)) {
            return false;
        }
        C1257O c1257o = (C1257O) obj;
        return this.f4353a == c1257o.f4353a && AbstractC5444k.m9023c(this.f4354b, c1257o.f4354b);
    }

    public final int hashCode() {
        long j8 = this.f4353a;
        return this.f4354b.hashCode() + (((int) (j8 ^ (j8 >>> 32))) * 31);
    }

    public final String toString() {
        return "Entry(atMs=" + this.f4353a + ", text=" + this.f4354b + ")";
    }
}
