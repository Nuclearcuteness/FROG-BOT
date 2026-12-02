package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.o4 */
/* loaded from: classes3.dex */
public final class C2550o4 {

    /* renamed from: a */
    public final String f9199a;

    /* renamed from: b */
    public final String f9200b;

    /* renamed from: c */
    public final String f9201c;

    public C2550o4(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "sid");
        AbstractC5444k.m9028h(str2, "pk");
        this.f9199a = str;
        this.f9200b = str2;
        this.f9201c = str3;
    }

    /* renamed from: a */
    public final String m4779a() {
        return this.f9201c;
    }

    /* renamed from: b */
    public final String m4780b() {
        return this.f9200b;
    }

    /* renamed from: c */
    public final String m4781c() {
        return this.f9199a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2550o4)) {
            return false;
        }
        C2550o4 c2550o4 = (C2550o4) obj;
        return AbstractC5444k.m9023c(this.f9199a, c2550o4.f9199a) && AbstractC5444k.m9023c(this.f9200b, c2550o4.f9200b) && AbstractC5444k.m9023c(this.f9201c, c2550o4.f9201c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f9199a.hashCode() * 31, 31, this.f9200b);
        String str = this.f9201c;
        return m503d + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BabaStreamConfig(sid=");
        sb.append(this.f9199a);
        sb.append(", pk=");
        sb.append(this.f9200b);
        sb.append(", capBase=");
        return AbstractC5147m.m8448s(sb, this.f9201c, ")");
    }
}
