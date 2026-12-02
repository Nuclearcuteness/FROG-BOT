package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.X1 */
/* loaded from: classes3.dex */
public final class C2312X1 {

    /* renamed from: a */
    public final String f8367a;

    /* renamed from: b */
    public final int f8368b;

    public C2312X1(String str, int i8) {
        AbstractC5444k.m9028h(str, "contentId");
        this.f8367a = str;
        this.f8368b = i8;
    }

    /* renamed from: a */
    public final int m4447a() {
        return this.f8368b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2312X1)) {
            return false;
        }
        C2312X1 c2312x1 = (C2312X1) obj;
        return AbstractC5444k.m9023c(this.f8367a, c2312x1.f8367a) && this.f8368b == c2312x1.f8368b;
    }

    public final int hashCode() {
        return (this.f8367a.hashCode() * 31) + this.f8368b;
    }

    public final String toString() {
        return "Entry(contentId=" + this.f8367a + ", episodes=" + this.f8368b + ")";
    }
}
