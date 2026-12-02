package p329l5;

import p195W6.AbstractC5444k;

/* renamed from: l5.m2 */
/* loaded from: classes3.dex */
public final class C9936m2 {

    /* renamed from: a */
    public final String f42450a;

    /* renamed from: b */
    public final Float f42451b;

    public C9936m2(String str, Float f8) {
        AbstractC5444k.m9028h(str, "label");
        this.f42450a = str;
        this.f42451b = f8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9936m2)) {
            return false;
        }
        C9936m2 c9936m2 = (C9936m2) obj;
        return AbstractC5444k.m9023c(this.f42450a, c9936m2.f42450a) && AbstractC5444k.m9023c(this.f42451b, c9936m2.f42451b);
    }

    public final int hashCode() {
        int hashCode = this.f42450a.hashCode() * 31;
        Float f8 = this.f42451b;
        return hashCode + (f8 == null ? 0 : f8.hashCode());
    }

    public final String toString() {
        return "DownloadStatus(label=" + this.f42450a + ", fraction=" + this.f42451b + ")";
    }
}
