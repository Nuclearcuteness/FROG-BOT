package p248c5;

import java.util.List;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p050F6.C1157z;
import p195W6.AbstractC5444k;

/* renamed from: c5.a */
/* loaded from: classes3.dex */
public final class C6536a {

    /* renamed from: d */
    public static final C6536a f26401d = new C6536a("any", "Anything", C1157z.f3959m);

    /* renamed from: a */
    public final String f26402a;

    /* renamed from: b */
    public final String f26403b;

    /* renamed from: c */
    public final List f26404c;

    public C6536a(String str, String str2, List list) {
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(str2, "label");
        AbstractC5444k.m9028h(list, "ids");
        this.f26402a = str;
        this.f26403b = str2;
        this.f26404c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6536a)) {
            return false;
        }
        C6536a c6536a = (C6536a) obj;
        return AbstractC5444k.m9023c(this.f26402a, c6536a.f26402a) && AbstractC5444k.m9023c(this.f26403b, c6536a.f26403b) && AbstractC5444k.m9023c(this.f26404c, c6536a.f26404c);
    }

    public final int hashCode() {
        return this.f26404c.hashCode() + AbstractC0203L.m503d(this.f26402a.hashCode() * 31, 31, this.f26403b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DiceSource(key=");
        sb.append(this.f26402a);
        sb.append(", label=");
        sb.append(this.f26403b);
        sb.append(", ids=");
        return AbstractC0165m.m379B(sb, this.f26404c, ")");
    }
}
