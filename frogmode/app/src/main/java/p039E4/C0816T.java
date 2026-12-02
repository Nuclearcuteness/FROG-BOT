package p039E4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: E4.T */
/* loaded from: classes3.dex */
public final class C0816T {

    /* renamed from: a */
    public final int f2948a;

    /* renamed from: b */
    public final String f2949b;

    /* renamed from: c */
    public final String f2950c;

    /* renamed from: d */
    public final Integer f2951d;

    /* renamed from: e */
    public final int f2952e;

    /* renamed from: f */
    public final int f2953f;

    /* renamed from: g */
    public final String f2954g;

    /* renamed from: h */
    public final boolean f2955h;

    public C0816T(int i8, String str, String str2, Integer num, int i9, int i10, String str3, boolean z8) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str3, "status");
        this.f2948a = i8;
        this.f2949b = str;
        this.f2950c = str2;
        this.f2951d = num;
        this.f2952e = i9;
        this.f2953f = i10;
        this.f2954g = str3;
        this.f2955h = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0816T)) {
            return false;
        }
        C0816T c0816t = (C0816T) obj;
        return this.f2948a == c0816t.f2948a && AbstractC5444k.m9023c(this.f2949b, c0816t.f2949b) && AbstractC5444k.m9023c(this.f2950c, c0816t.f2950c) && AbstractC5444k.m9023c(this.f2951d, c0816t.f2951d) && this.f2952e == c0816t.f2952e && this.f2953f == c0816t.f2953f && AbstractC5444k.m9023c(this.f2954g, c0816t.f2954g) && this.f2955h == c0816t.f2955h;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f2948a * 31, 31, this.f2949b);
        String str = this.f2950c;
        int hashCode = (m503d + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f2951d;
        return AbstractC0203L.m503d((((((hashCode + (num != null ? num.hashCode() : 0)) * 31) + this.f2952e) * 31) + this.f2953f) * 31, 31, this.f2954g) + (this.f2955h ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MalExportEntry(malId=");
        sb.append(this.f2948a);
        sb.append(", title=");
        sb.append(this.f2949b);
        sb.append(", format=");
        sb.append(this.f2950c);
        sb.append(", episodes=");
        sb.append(this.f2951d);
        sb.append(", watchedEpisodes=");
        sb.append(this.f2952e);
        sb.append(", score=");
        sb.append(this.f2953f);
        sb.append(", status=");
        sb.append(this.f2954g);
        sb.append(", rewatching=");
        return AbstractC7166j.m12520n(")", sb, this.f2955h);
    }
}
