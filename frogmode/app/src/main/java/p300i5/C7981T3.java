package p300i5;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: i5.T3 */
/* loaded from: classes3.dex */
public final class C7981T3 {

    /* renamed from: a */
    public final String f33374a;

    /* renamed from: b */
    public final String f33375b;

    /* renamed from: c */
    public final String f33376c;

    /* renamed from: d */
    public final boolean f33377d;

    /* renamed from: e */
    public final boolean f33378e;

    /* renamed from: f */
    public final C7854G f33379f;

    public C7981T3(String str, String str2, String str3, boolean z8, boolean z9, C7854G c7854g) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str2, "label");
        this.f33374a = str;
        this.f33375b = str2;
        this.f33376c = str3;
        this.f33377d = z8;
        this.f33378e = z9;
        this.f33379f = c7854g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7981T3)) {
            return false;
        }
        C7981T3 c7981t3 = (C7981T3) obj;
        return AbstractC5444k.m9023c(this.f33374a, c7981t3.f33374a) && AbstractC5444k.m9023c(this.f33375b, c7981t3.f33375b) && AbstractC5444k.m9023c(this.f33376c, c7981t3.f33376c) && this.f33377d == c7981t3.f33377d && this.f33378e == c7981t3.f33378e && this.f33379f.equals(c7981t3.f33379f);
    }

    public final int hashCode() {
        int m503d = AbstractC0203L.m503d(this.f33374a.hashCode() * 31, 31, this.f33375b);
        String str = this.f33376c;
        return this.f33379f.hashCode() + ((((((m503d + (str == null ? 0 : str.hashCode())) * 31) + (this.f33377d ? 1231 : 1237)) * 31) + (this.f33378e ? 1231 : 1237)) * 31);
    }

    public final String toString() {
        return "PlayerSourceOption(id=" + this.f33374a + ", label=" + this.f33375b + ", detail=" + this.f33376c + ", selected=" + this.f33377d + ", enabled=" + this.f33378e + ", onSelect=" + this.f33379f + ")";
    }
}
