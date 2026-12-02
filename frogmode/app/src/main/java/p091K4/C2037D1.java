package p091K4;

import java.util.List;
import p005A4.AbstractC0165m;
import p195W6.AbstractC5444k;

/* renamed from: K4.D1 */
/* loaded from: classes3.dex */
public final class C2037D1 {

    /* renamed from: a */
    public final Integer f7378a;

    /* renamed from: b */
    public final Integer f7379b;

    /* renamed from: c */
    public final List f7380c;

    public C2037D1(Integer num, Integer num2, List list) {
        this.f7378a = num;
        this.f7379b = num2;
        this.f7380c = list;
    }

    /* renamed from: a */
    public final List m4208a() {
        return this.f7380c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2037D1)) {
            return false;
        }
        C2037D1 c2037d1 = (C2037D1) obj;
        return AbstractC5444k.m9023c(this.f7378a, c2037d1.f7378a) && AbstractC5444k.m9023c(this.f7379b, c2037d1.f7379b) && AbstractC5444k.m9023c(this.f7380c, c2037d1.f7380c);
    }

    public final int hashCode() {
        Integer num = this.f7378a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f7379b;
        return this.f7380c.hashCode() + ((hashCode + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Season(number=");
        sb.append(this.f7378a);
        sb.append(", year=");
        sb.append(this.f7379b);
        sb.append(", episodes=");
        return AbstractC0165m.m379B(sb, this.f7380c, ")");
    }
}
