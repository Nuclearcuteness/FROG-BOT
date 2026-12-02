package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.Ka */
/* loaded from: classes3.dex */
public final class C2144Ka {

    /* renamed from: a */
    public final String f7772a;

    /* renamed from: b */
    public final String f7773b;

    public C2144Ka(String str, String str2) {
        this.f7772a = str;
        this.f7773b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2144Ka)) {
            return false;
        }
        C2144Ka c2144Ka = (C2144Ka) obj;
        return AbstractC5444k.m9023c(this.f7772a, c2144Ka.f7772a) && AbstractC5444k.m9023c(this.f7773b, c2144Ka.f7773b);
    }

    public final int hashCode() {
        return this.f7773b.hashCode() + (this.f7772a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ServerLink(url=");
        sb.append(this.f7772a);
        sb.append(", anchor=");
        return AbstractC5147m.m8448s(sb, this.f7773b, ")");
    }
}
