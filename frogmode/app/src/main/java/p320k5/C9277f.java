package p320k5;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: k5.f */
/* loaded from: classes3.dex */
public final class C9277f {

    /* renamed from: a */
    public final List f39106a;

    /* renamed from: b */
    public final ArrayList f39107b;

    /* renamed from: c */
    public final Map f39108c;

    /* renamed from: d */
    public final Map f39109d;

    public C9277f(List list, ArrayList arrayList, Map map, Map map2) {
        AbstractC5444k.m9028h(map, "previews");
        AbstractC5444k.m9028h(map2, "dimensions");
        this.f39106a = list;
        this.f39107b = arrayList;
        this.f39108c = map;
        this.f39109d = map2;
    }

    /* renamed from: a */
    public final String m15409a(String str, String str2) {
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "fallback");
        String str3 = (String) this.f39108c.get(str);
        if (str3 == null) {
            str3 = "";
        }
        if (AbstractC7049p.m12354c1(str3)) {
            return this.f39107b.size() + this.f39106a.size() == 1 ? str2 : "";
        }
        return str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9277f)) {
            return false;
        }
        C9277f c9277f = (C9277f) obj;
        return this.f39106a.equals(c9277f.f39106a) && this.f39107b.equals(c9277f.f39107b) && AbstractC5444k.m9023c(this.f39108c, c9277f.f39108c) && AbstractC5444k.m9023c(this.f39109d, c9277f.f39109d);
    }

    public final int hashCode() {
        return this.f39109d.hashCode() + ((this.f39108c.hashCode() + ((this.f39107b.hashCode() + (this.f39106a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AdultModelMedia(images=" + this.f39106a + ", videos=" + this.f39107b + ", previews=" + this.f39108c + ", dimensions=" + this.f39109d + ")";
    }
}
