package p091K4;

import p195W6.AbstractC5444k;

/* renamed from: K4.e */
/* loaded from: classes3.dex */
public final class C2405e {

    /* renamed from: a */
    public final String f8711a;

    /* renamed from: b */
    public final int f8712b;

    public C2405e(String str, int i8) {
        AbstractC5444k.m9028h(str, "table");
        this.f8711a = str;
        this.f8712b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2405e)) {
            return false;
        }
        C2405e c2405e = (C2405e) obj;
        return AbstractC5444k.m9023c(this.f8711a, c2405e.f8711a) && this.f8712b == c2405e.f8712b;
    }

    public final int hashCode() {
        return (this.f8711a.hashCode() * 31) + this.f8712b;
    }

    public final String toString() {
        return "Base(table=" + this.f8711a + ", offset=" + this.f8712b + ")";
    }
}
