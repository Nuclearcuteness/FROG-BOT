package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.lc */
/* loaded from: classes.dex */
public final class C2516lc {

    /* renamed from: a */
    public final int f9084a;

    /* renamed from: b */
    public final String f9085b;

    public C2516lc(int i8, String str) {
        this.f9084a = i8;
        this.f9085b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2516lc)) {
            return false;
        }
        C2516lc c2516lc = (C2516lc) obj;
        return this.f9084a == c2516lc.f9084a && AbstractC5444k.m9023c(this.f9085b, c2516lc.f9085b);
    }

    public final int hashCode() {
        int i8 = this.f9084a * 31;
        String str = this.f9085b;
        return i8 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "TmdbRef(id=" + this.f9084a + ", type=" + this.f9085b + ")";
    }
}
