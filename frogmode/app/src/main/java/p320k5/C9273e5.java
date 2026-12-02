package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.e5 */
/* loaded from: classes3.dex */
public final class C9273e5 {

    /* renamed from: a */
    public final int f39089a;

    /* renamed from: b */
    public final String f39090b;

    /* renamed from: c */
    public final int f39091c;

    /* renamed from: d */
    public final String f39092d;

    /* renamed from: e */
    public final String f39093e;

    public C9273e5(int i8, int i9, String str, String str2, String str3) {
        this.f39089a = i8;
        this.f39090b = str;
        this.f39091c = i9;
        this.f39092d = str2;
        this.f39093e = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9273e5)) {
            return false;
        }
        C9273e5 c9273e5 = (C9273e5) obj;
        return this.f39089a == c9273e5.f39089a && AbstractC5444k.m9023c(this.f39090b, c9273e5.f39090b) && this.f39091c == c9273e5.f39091c && AbstractC5444k.m9023c(this.f39092d, c9273e5.f39092d) && AbstractC5444k.m9023c(this.f39093e, c9273e5.f39093e);
    }

    public final int hashCode() {
        return this.f39093e.hashCode() + AbstractC0203L.m503d((AbstractC0203L.m503d(this.f39089a * 31, 31, this.f39090b) + this.f39091c) * 31, 31, this.f39092d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Season(number=");
        sb.append(this.f39089a);
        sb.append(", name=");
        sb.append(this.f39090b);
        sb.append(", episodeCount=");
        sb.append(this.f39091c);
        sb.append(", airDate=");
        sb.append(this.f39092d);
        sb.append(", poster=");
        return AbstractC5147m.m8448s(sb, this.f39093e, ")");
    }
}
