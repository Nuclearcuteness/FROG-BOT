package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.T */
/* loaded from: classes3.dex */
public final class C2258T {

    /* renamed from: a */
    public final String f8192a;

    /* renamed from: b */
    public final String f8193b;

    /* renamed from: c */
    public final String f8194c;

    /* renamed from: d */
    public final Integer f8195d;

    /* renamed from: e */
    public final int f8196e;

    /* renamed from: f */
    public final int f8197f;

    public C2258T(int i8, int i9, Integer num, String str, String str2, String str3) {
        this.f8192a = str;
        this.f8193b = str2;
        this.f8194c = str3;
        this.f8195d = num;
        this.f8196e = i8;
        this.f8197f = i9;
    }

    /* renamed from: a */
    public final String m4413a() {
        return this.f8194c;
    }

    /* renamed from: b */
    public final String m4414b() {
        return this.f8192a;
    }

    /* renamed from: c */
    public final Integer m4415c() {
        return this.f8195d;
    }

    /* renamed from: d */
    public final String m4416d() {
        return this.f8193b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2258T)) {
            return false;
        }
        C2258T c2258t = (C2258T) obj;
        return AbstractC5444k.m9023c(this.f8192a, c2258t.f8192a) && AbstractC5444k.m9023c(this.f8193b, c2258t.f8193b) && AbstractC5444k.m9023c(this.f8194c, c2258t.f8194c) && AbstractC5444k.m9023c(this.f8195d, c2258t.f8195d) && this.f8196e == c2258t.f8196e && this.f8197f == c2258t.f8197f;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f8192a.hashCode() * 31, 31, this.f8193b);
        String str = this.f8194c;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f8195d;
        return ((((hashCode + (num != null ? num.hashCode() : 0)) * 31) + this.f8196e) * 31) + this.f8197f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Candidate(id=");
        sb.append(this.f8192a);
        sb.append(", title=");
        sb.append(this.f8193b);
        sb.append(", englishTitle=");
        sb.append(this.f8194c);
        sb.append(", malId=");
        sb.append(this.f8195d);
        sb.append(", availableSub=");
        sb.append(this.f8196e);
        sb.append(", availableDub=");
        return AbstractC0203L.m514o(sb, this.f8197f, ")");
    }
}
