package p091K4;

import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;

/* renamed from: K4.d */
/* loaded from: classes3.dex */
public final class C2391d {

    /* renamed from: a */
    public final String f8665a;

    /* renamed from: b */
    public final int f8666b;

    /* renamed from: c */
    public final int f8667c;

    public C2391d(int i8, int i9, String str) {
        AbstractC5444k.m9028h(str, "base");
        this.f8665a = str;
        this.f8666b = i8;
        this.f8667c = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2391d)) {
            return false;
        }
        C2391d c2391d = (C2391d) obj;
        return AbstractC5444k.m9023c(this.f8665a, c2391d.f8665a) && this.f8666b == c2391d.f8666b && this.f8667c == c2391d.f8667c;
    }

    public final int hashCode() {
        return (((this.f8665a.hashCode() * 31) + this.f8666b) * 31) + this.f8667c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Alias(base=");
        sb.append(this.f8665a);
        sb.append(", argumentIndex=");
        sb.append(this.f8666b);
        sb.append(", delta=");
        return AbstractC0203L.m514o(sb, this.f8667c, ")");
    }
}
