package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.P1 */
/* loaded from: classes3.dex */
public final class C2205P1 {

    /* renamed from: a */
    public final String f8016a;

    /* renamed from: b */
    public final String f8017b;

    /* renamed from: c */
    public final String f8018c;

    public C2205P1(String str, String str2, String str3) {
        this.f8016a = str;
        this.f8017b = str2;
        this.f8018c = str3;
    }

    /* renamed from: a */
    public final String m4351a() {
        return this.f8017b;
    }

    /* renamed from: b */
    public final String m4352b() {
        return this.f8018c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2205P1)) {
            return false;
        }
        C2205P1 c2205p1 = (C2205P1) obj;
        return AbstractC5444k.m9023c(this.f8016a, c2205p1.f8016a) && AbstractC5444k.m9023c(this.f8017b, c2205p1.f8017b) && AbstractC5444k.m9023c(this.f8018c, c2205p1.f8018c);
    }

    public final int hashCode() {
        return this.f8018c.hashCode() + AbstractC0203L.m503d(this.f8016a.hashCode() * 31, 31, this.f8017b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Server(language=");
        sb.append(this.f8016a);
        sb.append(", name=");
        sb.append(this.f8017b);
        sb.append(", videoUrl=");
        return AbstractC5147m.m8448s(sb, this.f8018c, ")");
    }
}
