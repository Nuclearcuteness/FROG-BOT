package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.cb */
/* loaded from: classes3.dex */
public final class C2389cb {

    /* renamed from: a */
    public final String f8660a;

    /* renamed from: b */
    public final String f8661b;

    /* renamed from: c */
    public final String f8662c;

    /* renamed from: d */
    public final Integer f8663d;

    /* renamed from: e */
    public final Integer f8664e;

    public C2389cb(Integer num, Integer num2, String str, String str2, String str3) {
        this.f8660a = str;
        this.f8661b = str2;
        this.f8662c = str3;
        this.f8663d = num;
        this.f8664e = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2389cb)) {
            return false;
        }
        C2389cb c2389cb = (C2389cb) obj;
        return AbstractC5444k.m9023c(this.f8660a, c2389cb.f8660a) && AbstractC5444k.m9023c(this.f8661b, c2389cb.f8661b) && AbstractC5444k.m9023c(this.f8662c, c2389cb.f8662c) && AbstractC5444k.m9023c(this.f8663d, c2389cb.f8663d) && AbstractC5444k.m9023c(this.f8664e, c2389cb.f8664e);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f8660a.hashCode() * 31, 31, this.f8661b);
        String str = this.f8662c;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f8663d;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f8664e;
        return hashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "RiftCandidate(id=" + this.f8660a + ", title=" + this.f8661b + ", alternativeTitle=" + this.f8662c + ", year=" + this.f8663d + ", anilistId=" + this.f8664e + ")";
    }
}
