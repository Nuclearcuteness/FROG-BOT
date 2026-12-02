package p091K4;

import p195W6.AbstractC5444k;
import p271f3.AbstractC7166j;

/* renamed from: K4.i */
/* loaded from: classes.dex */
public final class C2461i {

    /* renamed from: a */
    public final long f8916a;

    /* renamed from: b */
    public final String f8917b;

    public C2461i(long j8, String str) {
        AbstractC5444k.m9028h(str, "url");
        this.f8916a = j8;
        this.f8917b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2461i)) {
            return false;
        }
        C2461i c2461i = (C2461i) obj;
        return this.f8916a == c2461i.f8916a && AbstractC5444k.m9023c(this.f8917b, c2461i.f8917b);
    }

    public final int hashCode() {
        return this.f8917b.hashCode() + (AbstractC7166j.m12518l(this.f8916a) * 31);
    }

    public final String toString() {
        return "Challenge(id=" + this.f8916a + ", url=" + this.f8917b + ")";
    }
}
