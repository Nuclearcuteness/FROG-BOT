package p320k5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: k5.b5 */
/* loaded from: classes3.dex */
public final class C9243b5 {

    /* renamed from: a */
    public final int f38964a;

    /* renamed from: b */
    public final String f38965b;

    /* renamed from: c */
    public final String f38966c;

    /* renamed from: d */
    public final String f38967d;

    /* renamed from: e */
    public final String f38968e;

    /* renamed from: f */
    public final int f38969f;

    public C9243b5(int i8, int i9, String str, String str2, String str3, String str4) {
        this.f38964a = i8;
        this.f38965b = str;
        this.f38966c = str2;
        this.f38967d = str3;
        this.f38968e = str4;
        this.f38969f = i9;
    }

    /* renamed from: a */
    public final int m15392a() {
        return this.f38964a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9243b5)) {
            return false;
        }
        C9243b5 c9243b5 = (C9243b5) obj;
        return this.f38964a == c9243b5.f38964a && AbstractC5444k.m9023c(this.f38965b, c9243b5.f38965b) && AbstractC5444k.m9023c(this.f38966c, c9243b5.f38966c) && AbstractC5444k.m9023c(this.f38967d, c9243b5.f38967d) && AbstractC5444k.m9023c(this.f38968e, c9243b5.f38968e) && this.f38969f == c9243b5.f38969f;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38964a * 31, 31, this.f38965b), 31, this.f38966c), 31, this.f38967d), 31, this.f38968e) + this.f38969f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Episode(number=");
        sb.append(this.f38964a);
        sb.append(", name=");
        sb.append(this.f38965b);
        sb.append(", overview=");
        sb.append(this.f38966c);
        sb.append(", airDate=");
        sb.append(this.f38967d);
        sb.append(", still=");
        sb.append(this.f38968e);
        sb.append(", runtime=");
        return AbstractC0203L.m514o(sb, this.f38969f, ")");
    }
}
