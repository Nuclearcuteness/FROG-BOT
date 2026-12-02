package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.Kc */
/* loaded from: classes3.dex */
public final class C2146Kc {

    /* renamed from: a */
    public final String f7774a;

    /* renamed from: b */
    public final String f7775b;

    /* renamed from: c */
    public final boolean f7776c;

    /* renamed from: d */
    public final boolean f7777d;

    public C2146Kc(String str, String str2, boolean z8, boolean z9) {
        this.f7774a = str;
        this.f7775b = str2;
        this.f7776c = z8;
        this.f7777d = z9;
    }

    /* renamed from: a */
    public final String m4282a() {
        return this.f7774a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2146Kc)) {
            return false;
        }
        C2146Kc c2146Kc = (C2146Kc) obj;
        return AbstractC5444k.m9023c(this.f7774a, c2146Kc.f7774a) && AbstractC5444k.m9023c(this.f7775b, c2146Kc.f7775b) && this.f7776c == c2146Kc.f7776c && this.f7777d == c2146Kc.f7777d;
    }

    public final int hashCode() {
        return ((AbstractC0203L.m503d(this.f7774a.hashCode() * 31, 31, this.f7775b) + (this.f7776c ? 1231 : 1237)) * 31) + (this.f7777d ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchCandidate(contentId=");
        sb.append(this.f7774a);
        sb.append(", title=");
        sb.append(this.f7775b);
        sb.append(", subbed=");
        sb.append(this.f7776c);
        sb.append(", dubbed=");
        return AbstractC7166j.m12520n(")", sb, this.f7777d);
    }
}
