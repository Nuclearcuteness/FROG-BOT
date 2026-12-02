package p193W4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p414v7.AbstractC11572P;

/* renamed from: W4.i2 */
/* loaded from: classes3.dex */
public final class C5359i2 {
    public static final C5355h2 Companion = new C5355h2();

    /* renamed from: a */
    public final String f21755a;

    /* renamed from: b */
    public final String f21756b;

    /* renamed from: c */
    public final String f21757c;

    public /* synthetic */ C5359i2(int i8, String str, String str2, String str3) {
        if (7 != (i8 & 7)) {
            AbstractC11572P.m18854e(i8, 7, C5351g2.INSTANCE.getDescriptor());
            throw null;
        }
        this.f21755a = str;
        this.f21756b = str2;
        this.f21757c = str3;
    }

    /* renamed from: a */
    public final String m8841a() {
        return this.f21756b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5359i2)) {
            return false;
        }
        C5359i2 c5359i2 = (C5359i2) obj;
        return AbstractC5444k.m9023c(this.f21755a, c5359i2.f21755a) && AbstractC5444k.m9023c(this.f21756b, c5359i2.f21756b) && AbstractC5444k.m9023c(this.f21757c, c5359i2.f21757c);
    }

    public final int hashCode() {
        return this.f21757c.hashCode() + AbstractC0203L.m503d(this.f21755a.hashCode() * 31, 31, this.f21756b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MangaSource(name=");
        sb.append(this.f21755a);
        sb.append(", url=");
        sb.append(this.f21756b);
        sb.append(", kind=");
        return AbstractC5147m.m8448s(sb, this.f21757c, ")");
    }

    public C5359i2(String str, String str2, String str3) {
        AbstractC5444k.m9028h(str, "name");
        AbstractC5444k.m9028h(str2, "url");
        AbstractC5444k.m9028h(str3, "kind");
        this.f21755a = str;
        this.f21756b = str2;
        this.f21757c = str3;
    }
}
