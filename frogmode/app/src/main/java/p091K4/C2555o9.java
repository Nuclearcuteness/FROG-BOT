package p091K4;

import p008B.AbstractC0203L;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;

/* renamed from: K4.o9 */
/* loaded from: classes3.dex */
public final class C2555o9 {

    /* renamed from: a */
    public final String f9209a;

    /* renamed from: b */
    public final String f9210b;

    /* renamed from: c */
    public final boolean f9211c;

    /* renamed from: d */
    public final String f9212d;

    /* renamed from: e */
    public final boolean f9213e;

    /* renamed from: f */
    public final String f9214f;

    public C2555o9(String str, String str2, boolean z8, String str3, boolean z9, String str4) {
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(str2, "label");
        this.f9209a = str;
        this.f9210b = str2;
        this.f9211c = z8;
        this.f9212d = str3;
        this.f9213e = z9;
        this.f9214f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2555o9)) {
            return false;
        }
        C2555o9 c2555o9 = (C2555o9) obj;
        return AbstractC5444k.m9023c(this.f9209a, c2555o9.f9209a) && AbstractC5444k.m9023c(this.f9210b, c2555o9.f9210b) && this.f9211c == c2555o9.f9211c && AbstractC5444k.m9023c(this.f9212d, c2555o9.f9212d) && this.f9213e == c2555o9.f9213e && AbstractC5444k.m9023c(this.f9214f, c2555o9.f9214f);
    }

    public final int hashCode() {
        int m503d = (AbstractC0203L.m503d(this.f9209a.hashCode() * 31, 31, this.f9210b) + (this.f9211c ? 1231 : 1237)) * 31;
        String str = this.f9212d;
        int hashCode = (((m503d + (str == null ? 0 : str.hashCode())) * 31) + (this.f9213e ? 1231 : 1237)) * 31;
        String str2 = this.f9214f;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProviderConfig(key=");
        sb.append(this.f9209a);
        sb.append(", label=");
        sb.append(this.f9210b);
        sb.append(", visible=");
        sb.append(this.f9211c);
        sb.append(", parent=");
        sb.append(this.f9212d);
        sb.append(", isEmbed=");
        sb.append(this.f9213e);
        sb.append(", downloadWorker=");
        return AbstractC5147m.m8448s(sb, this.f9214f, ")");
    }
}
