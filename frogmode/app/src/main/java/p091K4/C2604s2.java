package p091K4;

import com.anilili.data.model.SkipTimes;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.s2 */
/* loaded from: classes3.dex */
public final class C2604s2 {

    /* renamed from: a */
    public final String f9356a;

    /* renamed from: b */
    public final String f9357b;

    /* renamed from: c */
    public final SkipTimes f9358c;

    public C2604s2(String str, String str2, SkipTimes skipTimes) {
        AbstractC5444k.m9028h(str, "url");
        AbstractC5444k.m9028h(str2, "referer");
        this.f9356a = str;
        this.f9357b = str2;
        this.f9358c = skipTimes;
    }

    /* renamed from: a */
    public final String m4849a() {
        return this.f9357b;
    }

    /* renamed from: b */
    public final SkipTimes m4850b() {
        return this.f9358c;
    }

    /* renamed from: c */
    public final String m4851c() {
        return this.f9356a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2604s2)) {
            return false;
        }
        C2604s2 c2604s2 = (C2604s2) obj;
        return AbstractC5444k.m9023c(this.f9356a, c2604s2.f9356a) && AbstractC5444k.m9023c(this.f9357b, c2604s2.f9357b) && AbstractC5444k.m9023c(this.f9358c, c2604s2.f9358c);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f9356a.hashCode() * 31, 31, this.f9357b);
        SkipTimes skipTimes = this.f9358c;
        return m503d + (skipTimes == null ? 0 : skipTimes.hashCode());
    }

    public final String toString() {
        return "MegaPlayEmbed(url=" + this.f9356a + ", referer=" + this.f9357b + ", skip=" + this.f9358c + ")";
    }
}
