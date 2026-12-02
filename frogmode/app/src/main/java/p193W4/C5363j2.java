package p193W4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: W4.j2 */
/* loaded from: classes3.dex */
public final class C5363j2 {

    /* renamed from: a */
    public final String f21766a;

    /* renamed from: b */
    public final String f21767b;

    /* renamed from: c */
    public final String f21768c;

    /* renamed from: d */
    public final String f21769d;

    /* renamed from: e */
    public final boolean f21770e;

    public C5363j2(String str, String str2, String str3, String str4, boolean z8) {
        AbstractC5444k.m9028h(str, "id");
        this.f21766a = str;
        this.f21767b = str2;
        this.f21768c = str3;
        this.f21769d = str4;
        this.f21770e = z8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5363j2)) {
            return false;
        }
        C5363j2 c5363j2 = (C5363j2) obj;
        return AbstractC5444k.m9023c(this.f21766a, c5363j2.f21766a) && AbstractC5444k.m9023c(this.f21767b, c5363j2.f21767b) && AbstractC5444k.m9023c(this.f21768c, c5363j2.f21768c) && AbstractC5444k.m9023c(this.f21769d, c5363j2.f21769d) && this.f21770e == c5363j2.f21770e;
    }

    public final int hashCode() {
        return AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f21766a.hashCode() * 31, 31, this.f21767b), 31, this.f21768c), 31, this.f21769d) + (this.f21770e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Definition(id=");
        sb.append(this.f21766a);
        sb.append(", name=");
        sb.append(this.f21767b);
        sb.append(", baseUrl=");
        sb.append(this.f21768c);
        sb.append(", engine=");
        sb.append(this.f21769d);
        sb.append(", builtIn=");
        return AbstractC7166j.m12520n(")", sb, this.f21770e);
    }
}
