package p091K4;

import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.Ec */
/* loaded from: classes3.dex */
public final class C2062Ec {

    /* renamed from: a */
    public final String f7492a;

    /* renamed from: b */
    public final String f7493b;

    /* renamed from: c */
    public final List f7494c;

    public C2062Ec(String str, String str2, List list) {
        AbstractC5444k.m9028h(str, "label");
        AbstractC5444k.m9028h(str2, "pageUrl");
        this.f7492a = str;
        this.f7493b = str2;
        this.f7494c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2062Ec)) {
            return false;
        }
        C2062Ec c2062Ec = (C2062Ec) obj;
        return AbstractC5444k.m9023c(this.f7492a, c2062Ec.f7492a) && AbstractC5444k.m9023c(this.f7493b, c2062Ec.f7493b) && AbstractC5444k.m9023c(this.f7494c, c2062Ec.f7494c);
    }

    public final int hashCode() {
        return this.f7494c.hashCode() + AbstractC0203L.m503d(this.f7492a.hashCode() * 31, 31, this.f7493b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Catalog(label=");
        sb.append(this.f7492a);
        sb.append(", pageUrl=");
        sb.append(this.f7493b);
        sb.append(", episodes=");
        return AbstractC0165m.m379B(sb, this.f7494c, ")");
    }
}
