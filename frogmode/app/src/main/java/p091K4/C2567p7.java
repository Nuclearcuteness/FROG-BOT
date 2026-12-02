package p091K4;

import java.util.Set;
import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.p7 */
/* loaded from: classes3.dex */
public final class C2567p7 {

    /* renamed from: a */
    public final String f9247a;

    /* renamed from: b */
    public final String f9248b;

    /* renamed from: c */
    public final Set f9249c;

    /* renamed from: d */
    public final Integer f9250d;

    /* renamed from: e */
    public final String f9251e;

    public C2567p7(String str, String str2, Set set, Integer num, String str3) {
        this.f9247a = str;
        this.f9248b = str2;
        this.f9249c = set;
        this.f9250d = num;
        this.f9251e = str3;
    }

    /* renamed from: a */
    public final String m4795a() {
        return this.f9247a;
    }

    /* renamed from: b */
    public final String m4796b() {
        return this.f9248b;
    }

    /* renamed from: c */
    public final String m4797c() {
        return this.f9251e;
    }

    /* renamed from: d */
    public final Integer m4798d() {
        return this.f9250d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2567p7)) {
            return false;
        }
        C2567p7 c2567p7 = (C2567p7) obj;
        return AbstractC5444k.m9023c(this.f9247a, c2567p7.f9247a) && AbstractC5444k.m9023c(this.f9248b, c2567p7.f9248b) && AbstractC5444k.m9023c(this.f9249c, c2567p7.f9249c) && AbstractC5444k.m9023c(this.f9250d, c2567p7.f9250d) && AbstractC5444k.m9023c(this.f9251e, c2567p7.f9251e);
    }

    public final int hashCode() {
        int hashCode = (this.f9249c.hashCode() + AbstractC0203L.m503d(this.f9247a.hashCode() * 31, 31, this.f9248b)) * 31;
        Integer num = this.f9250d;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f9251e;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Show(slug=");
        sb.append(this.f9247a);
        sb.append(", title=");
        sb.append(this.f9248b);
        sb.append(", locales=");
        sb.append(this.f9249c);
        sb.append(", year=");
        sb.append(this.f9250d);
        sb.append(", type=");
        return AbstractC5147m.m8448s(sb, this.f9251e, ")");
    }
}
