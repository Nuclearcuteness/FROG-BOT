package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.A */
/* loaded from: classes3.dex */
public final class C1993A {

    /* renamed from: a */
    public final String f7196a;

    /* renamed from: b */
    public final String f7197b;

    public C1993A(String str, String str2) {
        this.f7196a = str;
        this.f7197b = str2;
    }

    /* renamed from: a */
    public final String m4153a() {
        return this.f7197b;
    }

    /* renamed from: b */
    public final String m4154b() {
        return this.f7196a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1993A)) {
            return false;
        }
        C1993A c1993a = (C1993A) obj;
        return AbstractC5444k.m9023c(this.f7196a, c1993a.f7196a) && AbstractC5444k.m9023c(this.f7197b, c1993a.f7197b);
    }

    public final int hashCode() {
        return this.f7197b.hashCode() + (this.f7196a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PageResponse(finalUrl=");
        sb.append(this.f7196a);
        sb.append(", body=");
        return AbstractC5147m.m8448s(sb, this.f7197b, ")");
    }
}
