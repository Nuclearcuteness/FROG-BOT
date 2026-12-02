package p320k5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: k5.L5 */
/* loaded from: classes3.dex */
public final class C9099L5 {

    /* renamed from: a */
    public final String f38183a;

    /* renamed from: b */
    public final String f38184b;

    /* renamed from: c */
    public final String f38185c;

    /* renamed from: d */
    public final String f38186d;

    /* renamed from: e */
    public final EnumC9062H4 f38187e;

    /* renamed from: f */
    public final boolean f38188f;

    /* renamed from: g */
    public final String f38189g;

    /* renamed from: h */
    public final boolean f38190h;

    /* renamed from: i */
    public final boolean f38191i;

    public C9099L5(String str, String str2, String str3, String str4, EnumC9062H4 enumC9062H4, String str5, boolean z8, boolean z9, int i8) {
        str4 = (i8 & 8) != 0 ? "" : str4;
        enumC9062H4 = (i8 & 16) != 0 ? null : enumC9062H4;
        boolean z10 = (i8 & 32) != 0;
        str5 = (i8 & 64) != 0 ? null : str5;
        z8 = (i8 & 128) != 0 ? true : z8;
        z9 = (i8 & 256) != 0 ? false : z9;
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str2, "name");
        this.f38183a = str;
        this.f38184b = str2;
        this.f38185c = str3;
        this.f38186d = str4;
        this.f38187e = enumC9062H4;
        this.f38188f = z10;
        this.f38189g = str5;
        this.f38190h = z8;
        this.f38191i = z9;
    }

    /* renamed from: a */
    public final boolean m15227a() {
        return !AbstractC5444k.m9023c(this.f38185c, "website") && this.f38190h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9099L5)) {
            return false;
        }
        C9099L5 c9099l5 = (C9099L5) obj;
        return AbstractC5444k.m9023c(this.f38183a, c9099l5.f38183a) && AbstractC5444k.m9023c(this.f38184b, c9099l5.f38184b) && AbstractC5444k.m9023c(this.f38185c, c9099l5.f38185c) && AbstractC5444k.m9023c(this.f38186d, c9099l5.f38186d) && this.f38187e == c9099l5.f38187e && this.f38188f == c9099l5.f38188f && AbstractC5444k.m9023c(this.f38189g, c9099l5.f38189g) && this.f38190h == c9099l5.f38190h && this.f38191i == c9099l5.f38191i;
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(AbstractC0203L.m503d(AbstractC0203L.m503d(this.f38183a.hashCode() * 31, 31, this.f38184b), 31, this.f38185c), 31, this.f38186d);
        EnumC9062H4 enumC9062H4 = this.f38187e;
        int hashCode = (((m503d + (enumC9062H4 == null ? 0 : enumC9062H4.hashCode())) * 31) + (this.f38188f ? 1231 : 1237)) * 31;
        String str = this.f38189g;
        return ((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.f38190h ? 1231 : 1237)) * 31) + (this.f38191i ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Definition(id=");
        sb.append(this.f38183a);
        sb.append(", name=");
        sb.append(this.f38184b);
        sb.append(", engine=");
        sb.append(this.f38185c);
        sb.append(", template=");
        sb.append(this.f38186d);
        sb.append(", mode=");
        sb.append(this.f38187e);
        sb.append(", builtIn=");
        sb.append(this.f38188f);
        sb.append(", alsoListedAs=");
        sb.append(this.f38189g);
        sb.append(", streams=");
        sb.append(this.f38190h);
        sb.append(", subtitles=");
        return AbstractC7166j.m12520n(")", sb, this.f38191i);
    }
}
