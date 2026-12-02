package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.r4 */
/* loaded from: classes3.dex */
public final class C2592r4 {

    /* renamed from: a */
    public final String f9328a;

    /* renamed from: b */
    public final String f9329b;

    /* renamed from: c */
    public final String f9330c;

    public C2592r4(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str3, "origin");
        this.f9328a = str;
        this.f9329b = str2;
        this.f9330c = str3;
    }

    /* renamed from: a */
    public final String m4831a() {
        return this.f9330c;
    }

    /* renamed from: b */
    public final String m4832b() {
        return this.f9329b;
    }

    /* renamed from: c */
    public final String m4833c() {
        return this.f9328a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2592r4)) {
            return false;
        }
        C2592r4 c2592r4 = (C2592r4) obj;
        return AbstractC5444k.m9023c(this.f9328a, c2592r4.f9328a) && AbstractC5444k.m9023c(this.f9329b, c2592r4.f9329b) && AbstractC5444k.m9023c(this.f9330c, c2592r4.f9330c);
    }

    public final int hashCode() {
        return this.f9330c.hashCode() + AbstractC0203L.m503d(this.f9328a.hashCode() * 31, 31, this.f9329b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BabaStreamSource(url=");
        sb.append(this.f9328a);
        sb.append(", type=");
        sb.append(this.f9329b);
        sb.append(", origin=");
        return AbstractC5147m.m8448s(sb, this.f9330c, ")");
    }
}
