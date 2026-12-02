package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.db */
/* loaded from: classes3.dex */
public final class C2403db {

    /* renamed from: a */
    public final String f8707a;

    /* renamed from: b */
    public final int f8708b;

    /* renamed from: c */
    public final C2445gb f8709c;

    /* renamed from: d */
    public final C2445gb f8710d;

    public C2403db(String str, int i8, C2445gb c2445gb, C2445gb c2445gb2) {
        this.f8707a = str;
        this.f8708b = i8;
        this.f8709c = c2445gb;
        this.f8710d = c2445gb2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2403db)) {
            return false;
        }
        C2403db c2403db = (C2403db) obj;
        return AbstractC5444k.m9023c(this.f8707a, c2403db.f8707a) && this.f8708b == c2403db.f8708b && AbstractC5444k.m9023c(this.f8709c, c2403db.f8709c) && AbstractC5444k.m9023c(this.f8710d, c2403db.f8710d);
    }

    public final int hashCode() {
        int hashCode = ((this.f8707a.hashCode() * 31) + this.f8708b) * 31;
        C2445gb c2445gb = this.f8709c;
        int hashCode2 = (hashCode + (c2445gb == null ? 0 : c2445gb.hashCode())) * 31;
        C2445gb c2445gb2 = this.f8710d;
        return hashCode2 + (c2445gb2 != null ? c2445gb2.hashCode() : 0);
    }

    public final String toString() {
        return "RiftEpisode(id=" + this.f8707a + ", number=" + this.f8708b + ", intro=" + this.f8709c + ", outro=" + this.f8710d + ")";
    }
}
