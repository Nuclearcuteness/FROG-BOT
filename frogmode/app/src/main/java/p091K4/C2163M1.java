package p091K4;

import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.M1 */
/* loaded from: classes3.dex */
public final class C2163M1 {

    /* renamed from: a */
    public final String f7867a;

    /* renamed from: b */
    public final String f7868b;

    /* renamed from: c */
    public final List f7869c;

    public C2163M1(String str, String str2, List list) {
        AbstractC5444k.m9028h(str, "title");
        AbstractC5444k.m9028h(str2, "path");
        this.f7867a = str;
        this.f7868b = str2;
        this.f7869c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2163M1)) {
            return false;
        }
        C2163M1 c2163m1 = (C2163M1) obj;
        return AbstractC5444k.m9023c(this.f7867a, c2163m1.f7867a) && AbstractC5444k.m9023c(this.f7868b, c2163m1.f7868b) && AbstractC5444k.m9023c(this.f7869c, c2163m1.f7869c);
    }

    public final int hashCode() {
        return this.f7869c.hashCode() + AbstractC0203L.m503d(this.f7867a.hashCode() * 31, 31, this.f7868b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Catalog(title=");
        sb.append(this.f7867a);
        sb.append(", path=");
        sb.append(this.f7868b);
        sb.append(", episodes=");
        return AbstractC0165m.m379B(sb, this.f7869c, ")");
    }
}
