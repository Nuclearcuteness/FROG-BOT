package p320k5;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: k5.d5 */
/* loaded from: classes3.dex */
public final class C9263d5 {

    /* renamed from: a */
    public final String f39042a;

    /* renamed from: b */
    public final String f39043b;

    /* renamed from: c */
    public final String f39044c;

    /* renamed from: d */
    public final String f39045d;

    public C9263d5(String str, String str2, String str3, String str4) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str2, "name");
        AbstractC5444k.m9028h(str3, "page");
        AbstractC5444k.m9028h(str4, "referer");
        this.f39042a = str;
        this.f39043b = str2;
        this.f39044c = str3;
        this.f39045d = str4;
    }

    /* renamed from: a */
    public static C9263d5 m15408a(C9263d5 c9263d5, String str) {
        String str2 = c9263d5.f39042a;
        String str3 = c9263d5.f39043b;
        String str4 = c9263d5.f39045d;
        c9263d5.getClass();
        AbstractC5444k.m9028h(str2, "id");
        AbstractC5444k.m9028h(str3, "name");
        AbstractC5444k.m9028h(str4, "referer");
        return new C9263d5(str2, str3, str, str4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9263d5)) {
            return false;
        }
        C9263d5 c9263d5 = (C9263d5) obj;
        return AbstractC5444k.m9023c(this.f39042a, c9263d5.f39042a) && AbstractC5444k.m9023c(this.f39043b, c9263d5.f39043b) && AbstractC5444k.m9023c(this.f39044c, c9263d5.f39044c) && AbstractC5444k.m9023c(this.f39045d, c9263d5.f39045d);
    }

    public final int hashCode() {
        return this.f39045d.hashCode() + AbstractC0203L.m503d(AbstractC0203L.m503d(this.f39042a.hashCode() * 31, 31, this.f39043b), 31, this.f39044c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaybackSource(id=");
        sb.append(this.f39042a);
        sb.append(", name=");
        sb.append(this.f39043b);
        sb.append(", page=");
        sb.append(this.f39044c);
        sb.append(", referer=");
        return AbstractC5147m.m8448s(sb, this.f39045d, ")");
    }
}
