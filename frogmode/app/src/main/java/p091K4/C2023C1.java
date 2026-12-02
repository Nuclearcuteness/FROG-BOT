package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.C1 */
/* loaded from: classes3.dex */
public final class C2023C1 {

    /* renamed from: a */
    public final String f7337a;

    /* renamed from: b */
    public final String f7338b;

    public C2023C1(String str, String str2) {
        this.f7337a = str;
        this.f7338b = str2;
    }

    /* renamed from: a */
    public final String m4197a() {
        return this.f7338b;
    }

    /* renamed from: b */
    public final String m4198b() {
        return this.f7337a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2023C1)) {
            return false;
        }
        C2023C1 c2023c1 = (C2023C1) obj;
        return AbstractC5444k.m9023c(this.f7337a, c2023c1.f7337a) && AbstractC5444k.m9023c(this.f7338b, c2023c1.f7338b);
    }

    public final int hashCode() {
        return this.f7338b.hashCode() + (this.f7337a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResult(url=");
        sb.append(this.f7337a);
        sb.append(", title=");
        return AbstractC5147m.m8448s(sb, this.f7338b, ")");
    }
}
