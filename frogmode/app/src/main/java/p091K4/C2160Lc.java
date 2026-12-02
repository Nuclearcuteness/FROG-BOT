package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.Lc */
/* loaded from: classes3.dex */
public final class C2160Lc {

    /* renamed from: a */
    public final String f7853a;

    /* renamed from: b */
    public final String f7854b;

    /* renamed from: c */
    public final Integer f7855c;

    /* renamed from: d */
    public final Integer f7856d;

    /* renamed from: e */
    public final String f7857e;

    public C2160Lc(Integer num, Integer num2, String str, String str2, String str3) {
        this.f7853a = str;
        this.f7854b = str2;
        this.f7855c = num;
        this.f7856d = num2;
        this.f7857e = str3;
    }

    /* renamed from: a */
    public final String m4312a() {
        return this.f7853a;
    }

    /* renamed from: b */
    public final Integer m4313b() {
        return this.f7856d;
    }

    /* renamed from: c */
    public final String m4314c() {
        return this.f7857e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2160Lc)) {
            return false;
        }
        C2160Lc c2160Lc = (C2160Lc) obj;
        return AbstractC5444k.m9023c(this.f7853a, c2160Lc.f7853a) && AbstractC5444k.m9023c(this.f7854b, c2160Lc.f7854b) && AbstractC5444k.m9023c(this.f7855c, c2160Lc.f7855c) && AbstractC5444k.m9023c(this.f7856d, c2160Lc.f7856d) && AbstractC5444k.m9023c(this.f7857e, c2160Lc.f7857e);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f7853a.hashCode() * 31, 31, this.f7854b);
        Integer num = this.f7855c;
        int hashCode = (m503d + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f7856d;
        int hashCode2 = (hashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.f7857e;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Season(contentId=");
        sb.append(this.f7853a);
        sb.append(", title=");
        sb.append(this.f7854b);
        sb.append(", seasonNumber=");
        sb.append(this.f7855c);
        sb.append(", episodeCount=");
        sb.append(this.f7856d);
        sb.append(", malId=");
        return AbstractC5147m.m8448s(sb, this.f7857e, ")");
    }
}
