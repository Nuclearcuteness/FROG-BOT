package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.k5 */
/* loaded from: classes3.dex */
public final class C2495k5 {

    /* renamed from: a */
    public final String f9017a;

    /* renamed from: b */
    public final String f9018b;

    public C2495k5(String str, String str2) {
        AbstractC5444k.m9028h(str, "url");
        this.f9017a = str;
        this.f9018b = str2;
    }

    /* renamed from: a */
    public final String m4715a() {
        return this.f9018b;
    }

    /* renamed from: b */
    public final String m4716b() {
        return this.f9017a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2495k5)) {
            return false;
        }
        C2495k5 c2495k5 = (C2495k5) obj;
        return AbstractC5444k.m9023c(this.f9017a, c2495k5.f9017a) && AbstractC5444k.m9023c(this.f9018b, c2495k5.f9018b);
    }

    public final int hashCode() {
        int hashCode = this.f9017a.hashCode() * 31;
        String str = this.f9018b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlixcloudResolvedStream(url=");
        sb.append(this.f9017a);
        sb.append(", playlistKey=");
        return AbstractC5147m.m8448s(sb, this.f9018b, ")");
    }
}
