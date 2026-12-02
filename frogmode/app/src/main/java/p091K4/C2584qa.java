package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.qa */
/* loaded from: classes3.dex */
public final class C2584qa {

    /* renamed from: a */
    public final String f9298a;

    /* renamed from: b */
    public final String f9299b;

    /* renamed from: c */
    public final Integer f9300c;

    /* renamed from: d */
    public final String f9301d;

    /* renamed from: e */
    public final boolean f9302e;

    public C2584qa(String str, String str2, Integer num, String str3, boolean z8) {
        this.f9298a = str;
        this.f9299b = str2;
        this.f9300c = num;
        this.f9301d = str3;
        this.f9302e = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2584qa)) {
            return false;
        }
        C2584qa c2584qa = (C2584qa) obj;
        return AbstractC5444k.m9023c(this.f9298a, c2584qa.f9298a) && AbstractC5444k.m9023c(this.f9299b, c2584qa.f9299b) && AbstractC5444k.m9023c(this.f9300c, c2584qa.f9300c) && AbstractC5444k.m9023c(this.f9301d, c2584qa.f9301d) && this.f9302e == c2584qa.f9302e;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f9298a.hashCode() * 31, 31, this.f9299b);
        Integer num = this.f9300c;
        return AbstractC0203L.m503d((m503d + (num == null ? 0 : num.hashCode())) * 31, 31, this.f9301d) + (this.f9302e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Variant(kwikUrl=");
        sb.append(this.f9298a);
        sb.append(", fansub=");
        sb.append(this.f9299b);
        sb.append(", resolution=");
        sb.append(this.f9300c);
        sb.append(", audio=");
        sb.append(this.f9301d);
        sb.append(", av1=");
        return AbstractC7166j.m12520n(")", sb, this.f9302e);
    }
}
