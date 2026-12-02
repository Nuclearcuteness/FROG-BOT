package p228a5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: a5.a1 */
/* loaded from: classes3.dex */
public final class C5973a1 {

    /* renamed from: a */
    public final String f23694a;

    /* renamed from: b */
    public final String f23695b;

    /* renamed from: c */
    public final String f23696c;

    /* renamed from: d */
    public final String f23697d;

    /* renamed from: e */
    public final boolean f23698e;

    public C5973a1(String str, String str2, String str3, String str4, boolean z8) {
        AbstractC5444k.m9028h(str4, "value");
        this.f23694a = str;
        this.f23695b = str2;
        this.f23696c = str3;
        this.f23697d = str4;
        this.f23698e = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5973a1)) {
            return false;
        }
        C5973a1 c5973a1 = (C5973a1) obj;
        return AbstractC5444k.m9023c(this.f23694a, c5973a1.f23694a) && AbstractC5444k.m9023c(this.f23695b, c5973a1.f23695b) && AbstractC5444k.m9023c(this.f23696c, c5973a1.f23696c) && AbstractC5444k.m9023c(this.f23697d, c5973a1.f23697d) && this.f23698e == c5973a1.f23698e;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f23694a.hashCode() * 31, 31, this.f23695b), 31, this.f23696c), 31, this.f23697d) + (this.f23698e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TvWebField(id=");
        sb.append(this.f23694a);
        sb.append(", label=");
        sb.append(this.f23695b);
        sb.append(", type=");
        sb.append(this.f23696c);
        sb.append(", value=");
        sb.append(this.f23697d);
        sb.append(", hasNext=");
        return AbstractC7166j.m12520n(")", sb, this.f23698e);
    }
}
