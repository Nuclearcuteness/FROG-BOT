package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.oa */
/* loaded from: classes3.dex */
public final class C2556oa {

    /* renamed from: a */
    public final String f9215a;

    /* renamed from: b */
    public final String f9216b;

    /* renamed from: c */
    public final Integer f9217c;

    public C2556oa(String str, String str2, Integer num) {
        this.f9215a = str;
        this.f9216b = str2;
        this.f9217c = num;
    }

    /* renamed from: a */
    public final String m4784a() {
        return this.f9215a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2556oa)) {
            return false;
        }
        C2556oa c2556oa = (C2556oa) obj;
        return AbstractC5444k.m9023c(this.f9215a, c2556oa.f9215a) && AbstractC5444k.m9023c(this.f9216b, c2556oa.f9216b) && AbstractC5444k.m9023c(this.f9217c, c2556oa.f9217c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f9215a.hashCode() * 31, 31, this.f9216b);
        Integer num = this.f9217c;
        return m503d + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "Candidate(session=" + this.f9215a + ", title=" + this.f9216b + ", episodes=" + this.f9217c + ")";
    }
}
