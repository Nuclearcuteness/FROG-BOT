package p091K4;

import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.z9 */
/* loaded from: classes3.dex */
public final class C2709z9 {

    /* renamed from: a */
    public final String f9679a;

    /* renamed from: b */
    public final String f9680b;

    /* renamed from: c */
    public final String f9681c;

    public C2709z9(String str, String str2, String str3) {
        this.f9679a = str;
        this.f9680b = str2;
        this.f9681c = str3;
    }

    /* renamed from: a */
    public final String m4908a() {
        return this.f9681c;
    }

    /* renamed from: b */
    public final String m4909b() {
        return this.f9680b;
    }

    /* renamed from: c */
    public final String m4910c() {
        return this.f9679a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2709z9)) {
            return false;
        }
        C2709z9 c2709z9 = (C2709z9) obj;
        return AbstractC5444k.m9023c(this.f9679a, c2709z9.f9679a) && AbstractC5444k.m9023c(this.f9680b, c2709z9.f9680b) && AbstractC5444k.m9023c(this.f9681c, c2709z9.f9681c);
    }

    public final int hashCode() {
        int hashCode = this.f9679a.hashCode() * 31;
        String str = this.f9680b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f9681c;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MiruroEmbedStream(url=");
        sb.append(this.f9679a);
        sb.append(", subtitleUrl=");
        sb.append(this.f9680b);
        sb.append(", subtitleLanguage=");
        return AbstractC5147m.m8448s(sb, this.f9681c, ")");
    }
}
